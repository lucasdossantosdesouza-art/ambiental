package br.gov.ms.imasul.siriema.util;


/**
 * @author jruiz
 *
 */
public class CpfCnpjUtil {

    private static final int[] WEIGHTCPF = {11, 10, 9, 8, 7, 6, 5, 4, 3, 2};
    private static final int[] WEIGHTCNPJ = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};


    private static int calculate(final String str, final int[] weight) {
        int sum = 0;
        for (int i = str.length() - 1, digit; i >= 0; i--) {
            digit = Integer.parseInt(str.substring(i, i + 1));
            sum += digit * weight[weight.length - str.length() + i];
        }
        sum = 11 - sum % 11;
        return sum > 9 ? 0 : sum;
    }


    public static boolean isValidCpf(String cpf) {

        cpf = cpf.replaceAll("[^\\d]","");

        if (cpf != null && validaCpf(cpf)) {
            Integer digit1 = calculate(cpf.substring(0, 9), WEIGHTCPF);
            Integer digit2 = calculate(cpf.substring(0, 9) + digit1, WEIGHTCPF);
            return cpf.equals(cpf.substring(0, 9) + digit1.toString() + digit2.toString());
        }
        return false;

    }

    private static boolean validaCpf(String cpf) {
        if (("".equals(cpf)) || (cpf == null) || (cpf.replace(cpf.substring(0,1), "").length() == 0) || (cpf.length() != 11)) {
            return false;
        }
        return true;
    }

    public static boolean isValidCnpj(String cnpj) {
        if (cnpj != null && validaCnpj(cnpj)) {
            Integer digit1 = calculate(cnpj.substring(0, 12), WEIGHTCNPJ);
            Integer digit2 = calculate(cnpj.substring(0, 12) + digit1, WEIGHTCNPJ);
            return cnpj.equals(cnpj.substring(0, 12) + digit1.toString() + digit2.toString());
        }
        return false;
    }

    private static boolean validaCnpj(String cnpj) {
        return cnpj.length() != 14 || cnpj.matches(cnpj.charAt(0) + "{14}");
    }

    public static String MascaraCPFCNPJ(String cpf_cnpj) {
        String resp = "";
        if (cpf_cnpj.length() <= 11) {
            resp = cpf_cnpj.substring(0,3)+"."+cpf_cnpj.substring(3,6)+"."+cpf_cnpj.substring(6,9)+"-"+cpf_cnpj.substring(9,cpf_cnpj.length());
        }
        else {
            resp = cpf_cnpj.substring(0,2)+"."+cpf_cnpj.substring(2,5)+"."+cpf_cnpj.substring(5,8)+"/"+cpf_cnpj.substring(8,12)+"-"+cpf_cnpj.substring(12,cpf_cnpj.length());
        }
        return resp;
    }


}
