define(function () {

    const MapsEnum = {
        RAPID_EYE: 'Mosaico_RapidEye',
        WORLD_VIEW: 'Mosaico_WorldView',
        LAND_SAT_2008: 'LandSat5_MS_2008',
        LAND_SAT_ATUALIZADO: 'LandSat8_MS_Atualizada',
        FUSAO_DECLIVIDADE_GRAUS: 'fusao_declividade_graus'
    };

    return {
        verificarMapa: function (nomeMapa) {
            switch(nomeMapa) {
                case MapsEnum.RAPID_EYE:
                    return true;
                case MapsEnum.WORLD_VIEW:
                    return true;
                case MapsEnum.LAND_SAT_2008:
                    return true;
                case MapsEnum.LAND_SAT_ATUALIZADO:
                    return true;
                case MapsEnum.FUSAO_DECLIVIDADE_GRAUS:
                    return true;
                default:
                    return false;
            }
            return false;
        },
        ajustarNomeMapa: function (nome) {
            switch(nome) {
                case MapsEnum.RAPID_EYE:
                    return "RapidEye";
                case MapsEnum.WORLD_VIEW:
                    return "WorldView";
                case MapsEnum.LAND_SAT_2008:
                    return "Landsat Anterior a 22/07/2008";
                case MapsEnum.LAND_SAT_ATUALIZADO:
                    return "Landsat Atual - 2020";
                case MapsEnum.FUSAO_DECLIVIDADE_GRAUS:
                    return "fusao_declividade_graus";
                default:
                    return "";
            }
            return "";
        }
    };
});