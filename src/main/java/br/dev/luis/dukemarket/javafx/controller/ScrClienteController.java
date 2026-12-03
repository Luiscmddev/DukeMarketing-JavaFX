package br.dev.luis.dukemarket.javafx.controller;

import br.dev.luis.dukemarket.javafx.DAO.ClienteDAO;
import br.dev.luis.dukemarket.javafx.model.Cliente;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author sesi2dib
 */
public class ScrClienteController implements Initializable {
    
    @FXML
    TableView<Cliente> tblCliente;

    @FXML
    TableColumn<Cliente, Integer> tcoId;

    @FXML
    TableColumn<Cliente, String> tcoNome;

    @FXML
    TableColumn<Cliente, String> tcoEndereco;

    @FXML
    TableColumn<Cliente, String> tcoCpf;

    @FXML
    TableColumn<Cliente, String> tcoCidade;

    @FXML
    TableColumn<Cliente, String> tcoUf;

    @FXML
    TableColumn<Cliente, Calendar> tcoDataCadastro;

    @FXML
    TextField txtId;

    @FXML
    TextField txtNome;

    @FXML
    TextField txtEndereco;

    @FXML
    TextField txtCpf;

    @FXML
    TextField txtCidade;

    @FXML
    TextField txtUf;

    @FXML
    DatePicker dtpDataCadastro;
    
    @FXML
    Button btnSair;

    ClienteDAO cDAO;
    Cliente cClicked;

    boolean flagNovo = false;
    
    private void bindColumns(){
        
        tcoId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tcoId.setStyle( "-fx-alignment: CENTER_RIGTH;");
        
        tcoNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tcoNome.setStyle("-fx-alignment: CENTER_RIGTH;");
        
        tcoEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));
        tcoEndereco.setStyle("-fx-alignment: CENTER_RIGTH;");
        
        tcoCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        tcoCpf.setStyle("-fx-alignment: CENTER_RIGTH;");
        
        tcoCidade.setCellValueFactory(new PropertyValueFactory<>("cidade"));
        tcoCidade.setStyle("-fx-alignment: CENTER_RIGTH;");
        
        tcoUf.setCellValueFactory(new PropertyValueFactory<>("uf"));
        tcoUf.setStyle("-fx-alignment: CENTER_RIGTH;");
        
        tcoDataCadastro.setCellValueFactory(new PropertyValueFactory<>("dataCadastro"));
        tcoDataCadastro.setStyle("-fx-alignment: CENTER_RIGTH;");
        
    }
    
    public void carregarDados(){
        
        this.cDAO = new ClienteDAO();
        
        this.tblCliente.getItems().setAll(cDAO.getResults());
    }
    
    @FXML
    private void btnNovoClicks(){
        txtId.setText("auto");
        txtId.setEditable(false);
        
        txtNome.setText("");
        txtNome.requestFocus();
        
        txtEndereco.setText("");
        txtEndereco.requestFocus();
        
        txtCpf.setText("");
        
        txtCidade.setText("");
        
        txtUf.setText("");
        
        dtpDataCadastro.setValue(null);
        
    }
    
    @FXML
    public void tblProdutoOnMouseClicked(){
        
        this.cClicked = tblCliente.getSelectionModel().getSelectedItem();
        
        if (cClicked != null) {
            
            txtId.setText(String.valueOf(cClicked.getId()));
            txtId.setEditable(false);
            
            txtNome.setText(cClicked.getNome());
            txtEndereco.setText(cClicked.getEndereco());
            
            txtCpf.setText(cClicked.getCpf());
            txtCidade.setText(cClicked.getCidade());
            txtUf.setText(cClicked.getUf());
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            formatter = formatter.withLocale(Locale.US);
            LocalDate date = LocalDate.parse(cClicked.getDataCadastro(), formatter);

            dtpDataCadastro.setValue(date);
            dtpDataCadastro.setEditable(false);

            this.flagNovo = false;
        }
    }

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        bindColumns();
        
        carregarDados();
    }    
    
    public void btnSalvarClick(){
        
        Cliente auxCliente = new Cliente();
        
        auxCliente.setNome(txtNome.getText());
        auxCliente.setEndereco(txtEndereco.getText());
        auxCliente.setCpf(txtCpf.getText());
        auxCliente.setCidade(txtCidade.getText());
        auxCliente.setUf(txtUf.getText());
        
        if (this.flagNovo) {
            
            this.cDAO.create(auxCliente);
        } else {
            auxCliente.setId(Integer.parseInt(txtId.getText()));
            this.cDAO.update(auxCliente);
        }
        
        this.carregarDados();
    }
    
     @FXML
    public void btnSairClick() {
        Stage stage = (Stage) btnSair.getScene().getWindow();
        stage.close();
    }
    
}