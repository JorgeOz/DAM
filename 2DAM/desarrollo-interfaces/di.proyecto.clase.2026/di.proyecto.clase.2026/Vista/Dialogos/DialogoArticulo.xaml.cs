using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using MahApps.Metro.Controls;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Shapes;
using di.proyecto.clase._2026.ViewModel;

namespace di.proyecto.clase._2026.Vista.Dialogos
{
    /// <summary>
    /// Interaction logic for DialogoArticulo.xaml
    /// </summary>
    public partial class DialogoArticulo : MetroWindow
    {
        private readonly ArticuloViewModel _viewModel;
        public DialogoArticulo(ArticuloViewModel viewModel)
        {
            InitializeComponent();
            _viewModel = viewModel;
            DataContext = _viewModel;
        }

        private async void MetroWindow_Loaded(object sender, RoutedEventArgs e)
        {
            await _viewModel.InicializaAsync();
        }


    }
}
