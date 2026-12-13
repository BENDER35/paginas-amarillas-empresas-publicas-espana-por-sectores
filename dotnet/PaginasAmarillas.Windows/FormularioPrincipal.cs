using PaginasAmarillas.Core;

namespace PaginasAmarillas.Windows;

/// <summary>
/// Ventana principal (Windows, WinForms): buscador por texto (vale teclear
/// el código de un sector, p. ej. «agr»), filtros por sector/tipo/ámbito,
/// lista de resultados, ficha de detalle y exportación.
/// </summary>
public sealed class FormularioPrincipal : Form
{
    private readonly BuscadorEmpresas _buscador;
    private Idiomas _t = new("es");
    private readonly TextBox _buscar = new() { Width = 280 };
    private readonly ComboBox _sectores = new() { DropDownStyle = ComboBoxStyle.DropDownList, Width = 260 };
    private readonly ComboBox _tipos = new() { DropDownStyle = ComboBoxStyle.DropDownList, Width = 180 };
    private readonly ComboBox _ambitos = new() { DropDownStyle = ComboBoxStyle.DropDownList, Width = 180 };
    private readonly ComboBox _idiomas = new() { DropDownStyle = ComboBoxStyle.DropDownList, Width = 150 };
    private readonly ListBox _lista = new() { Dock = DockStyle.Fill };
    private readonly TextBox _detalle = new() { Dock = DockStyle.Fill, Multiline = true, ReadOnly = true, ScrollBars = ScrollBars.Vertical, WordWrap = true };
    private readonly Label _estado = new() { Dock = DockStyle.Bottom, AutoSize = false, Height = 22 };

    public FormularioPrincipal()
    {
        _buscador = BuscadorEmpresas.Cargar(null);
        Text = _t["titulo"];
        ClientSize = new Size(1020, 680);
        MinimumSize = new Size(760, 480);

        var buscarLbl = new Label { Text = _t["buscar"] + ":", AutoSize = true };
        var btnBuscar = new Button { Text = "🔎" };
        var btnListar = new Button { Text = _t["listar"] };
        var btnExportar = new Button { Text = _t["exportar"] };
        var sectorLbl = new Label { Text = _t["sectores"] + ":", AutoSize = true };
        var tipoLbl = new Label { Text = _t["tipo"] + ":", AutoSize = true };
        var ambitoLbl = new Label { Text = _t["ambito"] + ":", AutoSize = true };
        var idiomaLbl = new Label { Text = _t["idioma"] + ":", AutoSize = true };

        var fila = new FlowLayoutPanel { Dock = DockStyle.Top, AutoSize = true, Padding = new Padding(8) };
        fila.Controls.AddRange([buscarLbl, _buscar, btnBuscar, sectorLbl, _sectores, tipoLbl, _tipos, ambitoLbl, _ambitos, idiomaLbl, _idiomas, btnListar, btnExportar]);

        var split = new SplitContainer { Dock = DockStyle.Fill, Orientation = Orientation.Horizontal, SplitterDistance = 260 };
        split.Panel1.Controls.Add(_lista);
        split.Panel2.Controls.Add(_detalle);

        Controls.Add(split); Controls.Add(fila); Controls.Add(_estado);
        _detalle.Text = $"{_t["escribe_busqueda"]}\n\n{_t["titulo"]}\n{_buscador.Total} {_t["cargadas"]}";

        RellenarCombos();
        _idiomas.SelectedItem = Idiomas.NombreVisible(_t.Codigo);

        btnBuscar.Click += (_, _) => Refrescar();
        btnListar.Click += (_, _) => { _buscar.Clear(); _sectores.SelectedIndex = 0; Refrescar(); };
        _buscar.KeyDown += (_, e) => { if (e.KeyCode == Keys.Enter) { Refrescar(); e.Handled = true; e.SuppressKeyPress = true; } };
        _sectores.SelectedIndexChanged += (_, _) => Refrescar();
        _tipos.SelectedIndexChanged += (_, _) => Refrescar();
        _ambitos.SelectedIndexChanged += (_, _) => Refrescar();
        _idiomas.SelectedIndexChanged += (_, _) =>
        {
            var cod = (_idiomas.SelectedItem?.ToString()) switch
            {
                "English" => "en", "Euskara" => "eu", "Asturianu (bable)" => "ast", _ => "es"
            };
            _t = new Idiomas(cod);
            Text = _t["titulo"]; btnListar.Text = _t["listar"]; btnExportar.Text = _t["exportar"];
            buscarLbl.Text = _t["buscar"] + ":"; sectorLbl.Text = _t["sectores"] + ":"; tipoLbl.Text = _t["tipo"] + ":";
            ambitoLbl.Text = _t["ambito"] + ":"; idiomaLbl.Text = _t["idioma"] + ":";
            RellenarCombos(); Refrescar();
            _detalle.Text = _t["escribe_busqueda"];
        };
        btnExportar.Click += (_, _) =>
        {
            using var dlg = new SaveFileDialog { Filter = "CSV (*.csv)|*.csv|JSON (*.json)|*.json", DefaultExt = "csv" };
            if (dlg.ShowDialog() == DialogResult.OK)
            {
                var actuales = _lista.Items.Cast<Empresa>().ToList();
                if (dlg.FileName.EndsWith(".json", StringComparison.OrdinalIgnoreCase)) _buscador.ExportarJson(dlg.FileName, actuales);
                else _buscador.ExportarCsv(dlg.FileName, actuales);
            }
        };
        _lista.SelectedIndexChanged += (_, _) =>
        {
            if (_lista.SelectedItem is Empresa e) _detalle.Text = e.Ficha(_t);
        };

        Refrescar();
    }

    private void RellenarCombos()
    {
        var sectorSel = _sectores.SelectedItem?.ToString();
        var tipoSel = _tipos.SelectedItem?.ToString();
        var ambitoSel = _ambitos.SelectedItem?.ToString();
        _sectores.Items.Clear(); _tipos.Items.Clear(); _ambitos.Items.Clear(); _idiomas.Items.Clear();
        _sectores.Items.Add(_t["todos_sectores"]);
        _buscador.Sectores().ForEach(c => _sectores.Items.Add(c + " — " + PaginasAmarillas.Core.CatalogoSectores.NombreDe(c)));
        _tipos.Items.Add(_t["todos_tipos"]); _buscador.Tipos().ForEach(x => _tipos.Items.Add(x));
        _ambitos.Items.Add(_t["todos_ambitos"]); _buscador.Ambitos().ForEach(x => _ambitos.Items.Add(x));
        foreach (var c in Idiomas.Codigos) _idiomas.Items.Add(Idiomas.NombreVisible(c));
        _sectores.SelectedItem = sectorSel != null && _sectores.Items.Contains(sectorSel) ? sectorSel : _t["todos_sectores"];
        _tipos.SelectedItem = _tipos.Items.Contains(tipoSel) ? tipoSel : _t["todos_tipos"];
        _ambitos.SelectedItem = _ambitos.Items.Contains(ambitoSel) ? ambitoSel : _t["todos_ambitos"];
        _idiomas.SelectedItem = Idiomas.NombreVisible(_t.Codigo);
    }

    private void Refrescar()
    {
        var r = _buscador.Buscar(_buscar.Text); // teclear solo «agr» también filtra por sector
        var tipo = _tipos.SelectedItem?.ToString() ?? "";
        var ambito = _ambitos.SelectedItem?.ToString() ?? "";
        var sector = _sectores.SelectedItem?.ToString() ?? "";
        if (tipo == _t["todos_tipos"]) tipo = "";
        if (ambito == _t["todos_ambitos"]) ambito = "";
        if (sector == _t["todos_sectores"]) sector = "";
        var lista = _buscador.Filtrar(r, tipo, ambito, sector).ToList();
        _lista.Items.Clear();
        foreach (var e in lista) _lista.Items.Add(e);
        _estado.Text = $"  {lista.Count} {_t["resultados"]}";
        if (lista.Count == 0) _detalle.Text = _t["sin_resultados"];
    }
}
