#language: en
Feature: Reserva y validación de citas con JQuery Datepicker
Como usuario
Quiero seleccionar y validar fechas en el calendario
Para asegurarme de que el Datepicker funciona correctamente

Scenario: Reserva de una cita seleccionando una fecha en el calendario
Given que abro la página principal de JQuery Datepicker
And cambio al iframe del calendario
When hago clic en el campo de selección de fecha
And selecciono el día 15 del mes actual
Then la fecha "15" del mes actual debe aparecer en el campo de texto

Scenario: Selección de una fecha específica en un mes diferente
Given que abro la página principal de JQuery Datepicker
And cambio al iframe del calendario
When hago clic en el campo de selección de fecha
And navego al próximo mes
And selecciono el día 10 del próximo mes
Then la fecha "10" del próximo mes debe aparecer en el campo de texto

Scenario: Validación de campo bloqueado
Given que abro la página principal de JQuery Datepicker
When intento ingresar manualmente una fecha en el campo de texto
Then no debería permitirse la edición manual
And solo debería ser posible seleccionar una fecha desde el calendario
