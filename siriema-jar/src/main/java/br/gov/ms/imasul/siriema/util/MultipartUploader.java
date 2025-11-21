package br.gov.ms.imasul.siriema.util;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;

public class MultipartUploader {

    public static String uploadArquivo(
            String baseUrl,
            Long pessoaId,
            Long documentoId,
            String nomeCampoArquivo,
            String nomeArquivo,
            byte[] arquivoBytes,
            String contentType
    ) throws IOException {

        String boundary = "----FormBoundary" + UUID.randomUUID().toString().replaceAll("-", "");
        String lineEnd = "\r\n";
        String twoHyphens = "--";

        // Montar URL final
        String targetUrl = String.format("%s/documentos/upload/%d/%d", baseUrl, pessoaId, documentoId);
        URL url = new URL(targetUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        // Configurações da requisição
        connection.setDoOutput(true);
        connection.setDoInput(true);
        connection.setUseCaches(false);
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Connection", "Keep-Alive");
        connection.setRequestProperty("Cache-Control", "no-cache");
        connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);

        // Monta corpo multipart
        DataOutputStream dos = new DataOutputStream(connection.getOutputStream());

        // Parte do arquivo
        dos.writeBytes(twoHyphens + boundary + lineEnd);
        dos.writeBytes("Content-Disposition: form-data; name=\"" + nomeCampoArquivo + "\"; filename=\"" + nomeArquivo + "\"" + lineEnd);
        dos.writeBytes("Content-Type: " + contentType + lineEnd);
        dos.writeBytes(lineEnd);
        dos.write(arquivoBytes);
        dos.writeBytes(lineEnd);

        // Encerrar multipart
        dos.writeBytes(twoHyphens + boundary + twoHyphens + lineEnd);
        dos.flush();
        dos.close();

        // Ler a resposta da API
        InputStream respostaStream;
        if (connection.getResponseCode() < HttpURLConnection.HTTP_BAD_REQUEST) {
            respostaStream = connection.getInputStream();
        } else {
            respostaStream = connection.getErrorStream();
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(respostaStream, "UTF-8"));
        String inputLine;
        StringBuilder resposta = new StringBuilder();

        while ((inputLine = in.readLine()) != null) {
            resposta.append(inputLine).append("\n");
        }

        in.close();
        return resposta.toString().trim();
    }
}