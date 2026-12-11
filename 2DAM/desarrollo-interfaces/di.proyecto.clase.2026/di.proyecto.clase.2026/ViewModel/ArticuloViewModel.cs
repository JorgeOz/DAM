using di.proyecto.clase._2026.Modelos;
using di.proyecto.clase._2026.Servicios;
using di.proyecto.clase._2026.Servicios.Interfaces;
using di.proyecto.clase._2026.ViewModel.Base;
using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Text;
using System.Text.RegularExpressions;
using System.Threading.Tasks;
using System.Windows;
using static System.Runtime.InteropServices.JavaScript.JSType;

namespace di.proyecto.clase._2026.ViewModel
{
    public sealed class ArticuloViewModel : ValidatableViewModel
    {

        #region Propiedades privadas
        private readonly ArticuloServicio _articuloServicio;

        private string _numSerie;
        private DateTime _fechaAlta;
        private Usuario? _usuarioAlta;
        private Modeloarticulo? _modeloArticulo;
        private Departamento? _departamento;
        private Espacio _espacio;
        private string? _observaciones;
        private Articulo? _dentroDe;
        // private Articulo? _articulo;
        private List<Departamento>? _listaDepartamentos;
        private List<Espacio>? _listaEspacios;
        private List<Articulo>? _listaArticulos;
        #endregion

        #region Propiedades publicas
        public string? Numserie
        {
            get => _numSerie;
            set => SetProperty(ref _numSerie, value);
        }
        [Required(ErrorMessage = "El número de serie es obligatorio")]

        public string? FechaAlta
        {
            get => _fechaAlta.ToString("dd/MM/yyyy");
            set
            {
                if (DateTime.TryParse(value, out DateTime fecha))
                {
                    SetProperty(ref _fechaAlta, fecha);
                }
                else
                {
                    // Manejar el caso en que la fecha no sea válida
                    SetProperty(ref _fechaAlta, DateTime.MinValue);
                }
            }
        }
        [Required(ErrorMessage = "La fecha de alta es obligatoria.")]

        public Usuario? Usuario
        {
            get => _usuarioAlta;
            set => SetProperty(ref _usuarioAlta, value);
        }

        public Modeloarticulo? Modelo
        {
            get => _modeloArticulo;
            set => SetProperty(ref _modeloArticulo, value);
        }

        public Departamento? Departamento
        {
            get => _departamento;
            set => SetProperty(ref _departamento, value);
        }

        public Espacio? Espacio
        {
            get => _espacio;
            set => SetProperty(ref _espacio, value);
        }

        public string? Observaciones
        {
            get => _observaciones;
            set => SetProperty(ref _observaciones, value);
        }

        public Articulo? DentroDe
        {
            get => _dentroDe;
            set => SetProperty(ref _dentroDe, value);
        }

        public List<Departamento>? ListaDepartamentos
        {
            get => _listaDepartamentos;
            set => SetProperty(ref _listaDepartamentos, value);
        }

        public List<Espacio>? ListaEspacios
        {
            get => _listaEspacios;
            set => SetProperty(ref _listaEspacios, value);
        }

        public List<Articulo>? ListaArticulos
        {
            get => _listaArticulos;
            set => SetProperty(ref _listaArticulos, value);
        }
        #endregion


        #region Constructor e Inicializa

        public ArticuloViewModel()
        {

            
        }

        public async Task InicializaAsync()
        {

        }

        #endregion


        #region Metodos publicos

        public async Task GuardarAsync()
        {
            //Valida todas las propiedades de la interfaz
            ValidateAll();

            if (!HasErrors)
            {
                Articulo articulo = new Articulo()
                {

                };

                //Llama al método Add del servicio para agregar el nuevo modelo
                _articuloServicio.Add(articulo);
                await _articuloServicio.SaveChangesAsync();

            }
            else
            {
                MessageBox.Show("Por favor, corrija los errores antes de guardar.", "Error de validación", MessageBoxButton.OK, MessageBoxImage.Error);

            }
        }


        #endregion


        #region Metodos privados

        #endregion
    }
}
