using di.proyecto.clase._2026.Datos.Repositorios;
using di.proyecto.clase._2026.Modelos;
using di.proyecto.clase._2026.Servicios;
using di.proyecto.clase._2026.Servicios.Interfaces;
using MahApps.Metro.Controls;
using MahApps.Metro.Controls.Dialogs;
using System;
using System.Threading.Tasks;
using System.Windows;

namespace di.proyecto.clase._2026.Vista.Dialogos
{
    /// <summary>
    /// Interaction logic for Login.xaml
    /// </summary>
    public partial class Login : MetroWindow
    {
        //Defino un campo privado para almacenar la referencia a la ventana principal
        private readonly Func<MainWindow> _mainWindowFactory;
        private readonly IUsuarioServicio _usuarioServicio;
        private readonly UsuarioSesion _usuarioSesion;

        //Constructor que inyecta la ventana principal como parámetro
        public Login(Func<MainWindow> mainWindowFactory, IUsuarioServicio usuarioServicio, UsuarioSesion usuarioSesion)
        {
            InitializeComponent();

            //Almaceno la referencia a la ventana principal en el campo privado
            _mainWindowFactory = mainWindowFactory;
            _usuarioServicio = usuarioServicio;
            _usuarioSesion = usuarioSesion;
        }

        private async void btnLogin_Click(object sender, RoutedEventArgs e)
        {
            //Definimos las variables para almacenar el nombre de usuario y la contraseña ingresados por el usuario
            string username = txtUsername.Text;
            string password = passClaveAcceso.Password;
            Usuario? usuario;

            if (string.IsNullOrEmpty(username) || string.IsNullOrEmpty(password))
            {
                await this.ShowMessageAsync("Error de inicio de sesión",
                    "Por favor, ingrese un nombre de usuario y una contraseña.");
            }
            else
            {
                try
                {
                    usuario = await _usuarioServicio.LoginAsync(username, password);

                    if (usuario != null)
                    {
                        _usuarioSesion.UsuarioActual = usuario;
                        MainWindow mainWindow = _mainWindowFactory();
                        Application.Current.MainWindow = mainWindow;
                        mainWindow.Show();
                        Close();
                    }
                    else
                    {
                        await this.ShowMessageAsync("Error de inicio de sesión",
                            "Nombre de usuario o contraseña incorrectos.");
                    }
                }
                catch (DataAccessException ex)
                {
                    await this.ShowMessageAsync("Error de base de datos", ex.Message);
                }
            }
        }
    }
}
