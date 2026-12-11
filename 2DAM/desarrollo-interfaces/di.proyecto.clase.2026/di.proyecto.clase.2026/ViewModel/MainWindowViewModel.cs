using di.proyecto.clase._2026.Servicios.Interfaces;
using di.proyecto.clase._2026.ViewModel.Base;
using di.proyecto.clase._2026.Vista.Dialogos;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Input;

namespace di.proyecto.clase._2026.ViewModel
{
    public class MainWindowViewModel : ValidatableViewModel
    {
        #region Propiedades privadas

        private readonly IDialogoServicio _dialogoServicio;

        #endregion


        #region Constructor e Inicializacion

        public MainWindowViewModel(IDialogoServicio dialogoServicio)
        {
            _dialogoServicio = dialogoServicio ?? throw new ArgumentNullException(nameof(dialogoServicio));
            Inicializar();
        }

        private void Inicializar()
        {
            ModeloArticuloCommand = CreateCommand(() => _dialogoServicio.Show<DialogoModeloArticulo>());
            ArticuloCommand = CreateCommand(() => _dialogoServicio.Show<DialogoArticulo>());
            UsuarioDialogo = CreateCommand(() => _dialogoServicio.Show<DialogoUsuario>());

        }

        #endregion


        #region Propiedades publicas
        public ICommand ModeloArticuloCommand { get; private set; }

        public ICommand ArticuloCommand { get; private set; }

        public ICommand UsuarioDialogo { get; private set; }

        #endregion

    }
}
