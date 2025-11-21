define(function () {
    return {
        query: function (url, whereClause, returnGeometry, geometry, callback) {
            require(["esri/tasks/query",
                    "esri/tasks/QueryTask"
            ], function (Query, QueryTask) {

                var query = new Query();
                query.where = whereClause;
                query.returnGeometry = returnGeometry;

                if (geometry) {
                    query.geometry = geometry;
                }

                var queryTask = new QueryTask(url);
                queryTask.execute(query, callback);
            });
        }
    };
});
