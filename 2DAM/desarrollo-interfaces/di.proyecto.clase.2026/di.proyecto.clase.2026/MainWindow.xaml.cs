using System.Text;
using System.Windows;
using MahApps.Metro.Controls;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using di.proyecto.clase._2026.Vista.Dialogos;
using di.proyecto.clase._2026.Servicios;
using di.proyecto.clase._2026.ViewModel;

namespace di.proyecto.clase._2026
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : MetroWindow
    {
        //Defino un campo privado readonly para almacenar la referencia a la fábrica de instancias de Login
        private readonly Func<Login> _loginFactory;
        private readonly UsuarioSesion _usuarioSesion;
        private readonly MainWindowViewModel _viewModel;

        //Constructor que inyecta la fábrica de instancias de Login como parámetro
        public MainWindow(Func<Login> loginFactory, UsuarioSesion usuarioSesion, MainWindowViewModel viewModel)
        {
            InitializeComponent();

            //Almaceno la referencia a la fábrica de instancias de Login en el campo privado readonly
            _loginFactory = loginFactory ?? throw new ArgumentNullException(nameof(loginFactory));
            _usuarioSesion = usuarioSesion ?? throw new ArgumentNullException(nameof(usuarioSesion));
            _viewModel = viewModel ?? throw new ArgumentNullException(nameof(viewModel));
            DataContext = _viewModel;
        }

        private void Button_Logout(object sender, RoutedEventArgs e)
        {
            _usuarioSesion.CerrarSesion();

            //Creo una nueva instancia de la ventana de login usando la fábrica inyectada
            Login login = _loginFactory();

            //Establezco la ventana de login como la ventana principal de la aplicación
            Application.Current.MainWindow = login;

            //Muestro la ventana de login y cierro la ventana principal
            login.Show();
            this.Close();


        }

        private void MetroWindow_Loaded(object sender, RoutedEventArgs e)
        {

            tbNombreUsuario.Text = _usuarioSesion.UsuarioActual?.Nombre + " " + _usuarioSesion.UsuarioActual?.Apellido1 ?? "Usuario no autenticado";

        }
    }
}