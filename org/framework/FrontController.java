package org.framework;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.ModuleLayer.Controller;
import java.net.MalformedURLException;
import java.rmi.ServerException;
import java.util.Vector;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author NYRANTO
 */
public class FrontController extends HttpServlet {


            String packageSource;
            Vector<Class>  listeController;

            public void init() {
                try{
                    this.packageSource = this.getInitParameter("package-source");
                }   catch (Execption e){
                    throw new RuntimeException();
                }
            }

            private String getInitParameter(String string) {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'getInitParameter'");
            }

            public String modifierClassPath(String classpath){
                classpath = classpath.substring(1);
                classpath = classpath.replace("%20", " ");
                return classpath;
            }

            public void getListeController() throws MalformedURLException, ClassNotFoundException {
                ServelContext ServelContext = getServletContext();
                Class getServletContext;
                String classpath = this.modifierClassPath(getServletContext.getResource(this.packageSource).getPath());
                File classPathDirectory = new File(classpath);
                this.listeController = new Vector<Class>();

                for(File file : classPathDirectory.listFiles()) {
                    if (file.isFile() && file.getName().endsWith("class")) {
                        String className = file.getName().substring(0,file.getName().length() - 6);
                        Class<?> class1 = Thread.currentThread().getContextClassLoader().loadClass(this.packageSource.split("classes/")[1].replace("/", ".") + className);
                        if (class1.isAnnotationPresent(Controller.class)) {
                            this.listeController.add(class1);
                        }
                    }
                }
            }

            @Override
            protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
                try {
                    this.processRequest(request, response);
                } catch (ClassNotFoundException e) {
                    // TODO: handle exception
                    e.printStackTrace();
                }
                catch (ServletException e) {
                    // TODO: handle exception
                    e.printStackTrace();
                }
                catch (IOException e) {
                   // TODO: handle exception
                    e.printStackTrace();
                }
            }
        
            @Override9
            protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
                try {
                    this.processRequest(request, response);
                } catch (ClassNotFoundException e) {
                    // TODO: handle exception
                    e.printStackTrace();
                }
                catch (ServletException e) {
                    // TODO: handle exception
                    e.printStackTrace();
                }
                catch (IOException e) {
                   // TODO: handle exception
                    e.printStackTrace();
                }
            }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, ClassNotFoundException {
        PrintWriter out = response.getWriter();
         String print = "";
         if (this.listeController != null) {
            for (int i = 0; i <this.listeController.size() ; i++) {
                print += listeController.elementAt(i).getName()+"\n"; 
            }
         }
            else{
                this.getListeController();
                for (int i = 0; i < this.listeController.size(); i++) {
                    print += listeController.elementAt(i).getName()+"\n";
                }
            }
            out.println(print);
            out.close();
        }
    

} 


