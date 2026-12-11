using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using MahApps.Metro.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Shapes;
using di.proyecto.clase._2026.ViewModel;
using MahApps.Metro.Controls.Dialogs;

namespace di.proyecto.clase._2026.Vista.Dialogos
{
    /// <summary>
    /// Interaction logic for DialogoModeloArticulo.xaml
    /// </summary>
    public partial class DialogoModeloArticulo : MetroWindow
    {
        private readonly ModeloArticuloViewModel _viewModel;
        public DialogoModeloArticulo(ModeloArticuloViewModel viewModel)
        {
            InitializeComponent();
            _viewModel = viewModel;
            DataContext = _viewModel;
        }

        private async void MetroWindow_Loaded(object sender, RoutedEventArgs e)
        {
           await _viewModel.InicializaAsync();
        }

        private async void btnGuardar_Click(object sender, RoutedEventArgs e)
        {
            try
            {
                await _viewModel.GuardarAsync();
                DialogResult = true;
            }
            catch (Exception ex)
            {
               await this.ShowMessageAsync("ERROR DE LA BASE DE DATOS",
                   $"Error al guardar el modelo de artículo: {ex.Message}");
            }
        }
    }
}
