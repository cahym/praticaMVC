package br.ufscar.web.controller;

import com.google.gson.Gson;
import dto.EmpregadoDTO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.EmpregadoService;
import java.io.IOException;
import java.util.Map;

@WebServlet (urlPatterns = "/api/empregados")
public class EmpregadoServlet extends HttpServlet {
    private final EmpregadoService service = new EmpregadoService();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        gson.toJson(service.listar(), resp.getWriter());
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        try{
            EmpregadoDTO entrada =gson.fromJson(req.getReader(), EmpregadoDTO.class);
            EmpregadoDTO criado = service.cadastrar(entrada);
            resp.setStatus(HttpServletResponse.SC_CREATED); //201
            gson.toJson(criado, resp.getWriter());
        }catch (IllegalArgumentException e){
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST); //400
            gson.toJson(Map.of("erro", e.getMessage()), resp.getWriter());
        } catch (com.google.gson.JsonParseException e){
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST); //400
            gson.toJson(Map.of("erro", "JSON inválido"), resp.getWriter());
        }
    }
}
