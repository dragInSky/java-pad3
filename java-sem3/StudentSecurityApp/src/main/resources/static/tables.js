$(function () {
    $('.js-list-table').DataTable({
        order: [],
        columnDefs: [{ orderable: false, targets: -1 }],
        language: {
            lengthMenu: 'Строк на странице: _MENU_',
            search: 'Поиск:',
            info: 'Строки _START_–_END_ из _TOTAL_',
            infoEmpty: 'Строк пока нет',
            infoFiltered: '(всего _MAX_)',
            emptyTable: 'Пока нет записей',
            zeroRecords: 'Записей не найдено',
            paginate: {
                previous: 'Назад',
                next: 'Вперёд'
            }
        }
    });
});
