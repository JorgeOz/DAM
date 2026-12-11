using di.proyecto.clase._2026.Modelos;
using di.proyecto.clase._2026.Servicios;
using di.proyecto.clase._2026.ViewModel.Base;
using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Input;

namespace di.proyecto.clase._2026.ViewModel
{
    public sealed class ModeloArticuloViewModel : ValidatableViewModel
    {
        #region Propiedades privadas

        //Inyectamos el servicio de modelo de artículo para acceder a los métodos de la clase ModeloArticuloServicio
        private readonly ModeloArticuloServicio _modeloArticuloServicio;

        //Definimos las propiedades privadas que se utilizarán para almacenar los valores de las propiedades públicas
        private string? _nombre;
        private string? _descripcion;
        private string? _modelo;
        private string? _marca;
        private Tipoarticulo? _tipoarticulo;
        private string _errorMessage;

        //Definimos la propiedad privada que se utilizará para almacenar la lista de tipos de artículos
        private List<Tipoarticulo>? _tiposArticulos = new();

        #endregion

        #region Propiedades publicas
        [Required(ErrorMessage = "El nombre es obligatorio")]
        [StringLength(45, ErrorMessage = "El nombre no puede tener más de 45 caracteres")]
        public string? Nombre
        {
            get => _nombre;
            set => SetProperty(ref _nombre, value);
        }

        public string? Descripcion
        {
            get => _descripcion;
            set => SetProperty(ref _descripcion, value);
        }

        [StringLength(255, ErrorMessage = "El nombre no puede tener más de 255 caracteres")]

        public string? Modelo
        {
            get => _modelo;
            set => SetProperty(ref _modelo, value);
        }

        [StringLength(255, ErrorMessage = "El nombre no puede tener más de 255 caracteres")]
        public string? Marca
        {
            get => _marca;
            set => SetProperty(ref _marca, value);
        }

        [Required(ErrorMessage = "El tipo de artículo es obligatorio")]
        public Tipoarticulo? Tipoarticulo
        {
            get => _tipoarticulo;
            set => SetProperty(ref _tipoarticulo, value);
        }

        public List<Tipoarticulo>? TiposArticulos
        {
            get => _tiposArticulos;
            set => SetProperty(ref _tiposArticulos, value);
        }

        public string ErrorMessage
        {
            get => _errorMessage;
            set => SetProperty(ref _errorMessage, value);
        }

        #endregion

        #region Constructor e Inicializa

        //Constructor de la clase. Se inyecta el servicio de modelo de artículo para poder acceder a los métodos de la clase.
        public ModeloArticuloViewModel(ModeloArticuloServicio modeloArticuloServicio)
        {
            //Inyectamos el objeto ModeloArticuloServicio
            _modeloArticuloServicio = modeloArticuloServicio;

            //Inicializamos la lista de tipos de artículos como una lista vacía
            _tiposArticulos = new List<Tipoarticulo>();

        }

        /// <summary>
        /// Inicializa la lista de tipos de artículos desde el servicio.
        /// </summary>
        /// <returns>Una tarea porque se trata de un método asíncrono</returns>
        public async Task InicializaAsync()
        {
            //Obtenemos la lista de tipos de artículos desde el servicio y la asignamos a la propiedad TiposArticulos
            TiposArticulos = await _modeloArticuloServicio.ObtenerTiposAsync();
        }

        #endregion

        #region Metodos privados


        #endregion

        #region Metodos publicos

        public async Task GuardarAsync()
        {
            //Valida todas las propiedades de la interfaz
            ValidateAll();

            if (!HasErrors)
            {
                Modeloarticulo modelo = new Modeloarticulo()
                {
                    Nombre = Nombre?.Trim(),
                    Descripcion = Descripcion?.Trim(),
                    Modelo = Modelo?.Trim(),
                    Marca = Marca?.Trim(),
                    Tipo = Tipoarticulo?.Idtipoarticulo

                };

                //Llama al método Add del servicio para agregar el nuevo modelo
                _modeloArticuloServicio.Add(modelo);
                await _modeloArticuloServicio.SaveChangesAsync();

            }
            else
            {
                MessageBox.Show("Por favor, corrija los errores antes de guardar.", "Error de validación", MessageBoxButton.OK, MessageBoxImage.Error);

            }
        }

        #endregion


    }
}
