package com.ul.lms.controller;

import com.ul.lms.bo.BoFactory;
import com.ul.lms.bo.custom.LaptopBo;
import com.ul.lms.bo.custom.ProgramBo;
import com.ul.lms.bo.custom.StudentBo;
import com.ul.lms.dto.CustomRegistrationDto;
import com.ul.lms.dto.LaptopDto;
import com.ul.lms.dto.ProgramDto;
import com.ul.lms.dto.StudentDto;
import com.ul.lms.view.tm.LaptopTm;
import com.ul.lms.view.tm.ProgramTm;
import com.ul.lms.view.tm.StudentTm;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;

import java.sql.SQLException;
import java.util.Optional;

public class MainFormController {

    public TextField txtName;
    public TextField txtContact;
    public TableView<StudentTm> tblStudent;
    public TableColumn colStudentId;
    public TableColumn colStudentName;
    public TableColumn colContact;
    public TableColumn colDelete;
    public TableColumn colSeeMore;
    public Button btnStudentSave;
    public TextField txtLaptopBrand;
    public TableView<LaptopTm> tblLaptop;
    public TableColumn colLapId;
    public TableColumn colBrand;
    public TableColumn colLapDelete;
    public ComboBox<Long> cmbStudent;
    public TextField txtStudentSearch;
    public TextField txtLapSearch;
    public Button btnLaptopSave;
    public TextField txtTitle;
    public TextField txtCredit;
    public Button btnProgramSave;
    public TextField txtProgramSearch;
    public TableView<ProgramTm> tblProgram;
    public TableColumn colProgramId;
    public TableColumn colTitle;
    public TableColumn colCredit;
    public TableColumn colDeleteProgram;
    public TextField txtRegistrationSearch;
    public TableView<CustomRegistrationDto> tblRegistration;
    public TableColumn colRegId;
    public TableColumn colRegDate;
    public TableColumn colStudent;
    public TableColumn colProgram;
    public ComboBox<Long> cmbStudents;
    public Button btnRegister;
    public ComboBox<Long> cmbPrograms;

    private final StudentBo studentBo = BoFactory.getInstance().getBo(BoFactory.BoType.STUDENT);
    private final LaptopBo laptopBo = BoFactory.getInstance().getBo(BoFactory.BoType.LAPTOP);
    private final ProgramBo programBo = BoFactory.getInstance().getBo(BoFactory.BoType.PROGRAM);

    public void initialize() throws SQLException, ClassNotFoundException {
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colStudentName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        colSeeMore.setCellValueFactory(new PropertyValueFactory<>("seeMoreBtn"));
        colDelete.setCellValueFactory(new PropertyValueFactory<>("deleteBtn"));
        colLapId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        colLapDelete.setCellValueFactory(new PropertyValueFactory<>("deleteBtn"));
        colProgramId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colCredit.setCellValueFactory(new PropertyValueFactory<>("credit"));
        colDeleteProgram.setCellValueFactory(new PropertyValueFactory<>("deleteBtn"));
        colRegId.setCellValueFactory(new PropertyValueFactory<>("deleteBtn"));
        colRegDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colStudent.setCellValueFactory(new PropertyValueFactory<>("student"));
        colProgram.setCellValueFactory(new PropertyValueFactory<>("title"));
        loadAllStudents();
        loadAllStudentsForLaptopSection();
        loadAllLaptops();
        loadAllPrograms();
        loadAllProgramsForRegistration();
        loadAllRegistrations();
        //------------Listener-------------
        tblStudent.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (null != newValue) {
                selectedStudentTm = newValue;
                txtName.setText(newValue.getName());
                txtContact.setText(newValue.getContact());
                btnStudentSave.setText("Update Student");
            }
        });
        //------------Listener-------------
    }

    private void loadAllStudentsForLaptopSection() throws SQLException, ClassNotFoundException {
        ObservableList<Long> observableList = FXCollections.observableArrayList();
        for (StudentDto dto : studentBo.findAllStudents()) {
            observableList.add(dto.getId());
        }
        cmbStudent.setItems(observableList);
        cmbStudents.setItems(observableList);
    }

    private void loadAllProgramsForRegistration() throws SQLException, ClassNotFoundException {
        ObservableList<Long> observableList = FXCollections.observableArrayList(programBo.findAllStudentIds());
        cmbPrograms.setItems(observableList);
    }

    private StudentTm selectedStudentTm = null;

    private void loadAllStudents() throws SQLException, ClassNotFoundException {
        ObservableList<StudentTm> tmList = FXCollections.observableArrayList();
        for (StudentDto dto : studentBo.findAllStudents()) {
            Button deleteButton = new Button("Delete");
            deleteButton.setStyle("-fx-background-color: #c0392b");
            deleteButton.setTextFill(Color.color(1, 1, 1));
            Button seeMoreButton = new Button("See More");
            seeMoreButton.setStyle("-fx-background-color: #2980b9");
            seeMoreButton.setTextFill(Color.color(1, 1, 1));
            StudentTm tm = new StudentTm(dto.getId(), dto.getName(), dto.getContact(), deleteButton, seeMoreButton);
            tmList.add(tm);
            deleteButton.setOnAction(e -> {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure?", ButtonType.YES, ButtonType.NO);
                Optional<ButtonType> selectedButtonData = alert.showAndWait();
                if (selectedButtonData.get().equals(ButtonType.YES)) {
                    try {
                        studentBo.deleteStudent(tm.getId());
                        new Alert(Alert.AlertType.INFORMATION, "Student Deleted!").show();
                        loadAllStudents();
                    } catch (Exception ex) {
                        new Alert(Alert.AlertType.ERROR, "Try Again!").show();
                    }
                }
            });
        }
        tblStudent.setItems(tmList);
    }

    public void btnSaveStudentOnAction(ActionEvent actionEvent) {
        StudentDto dto = new StudentDto();
        dto.setName(txtName.getText());
        dto.setContact(txtContact.getText());
        if (btnStudentSave.getText().equals("Update Student")) {
            if (selectedStudentTm == null) {
                new Alert(Alert.AlertType.ERROR, "Try Again!").show();
                return;
            }
            try {
                dto.setId(selectedStudentTm.getId());
                studentBo.updateStudent(dto);
                new Alert(Alert.AlertType.INFORMATION, "Student Updated!").show();
                selectedStudentTm = null;
                btnStudentSave.setText("Save Student");
                loadAllStudents();
                txtName.clear();
                txtContact.clear();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Try Again!").show();
            }
        } else {
            try {
                studentBo.saveStudent(dto);
                new Alert(Alert.AlertType.INFORMATION, "Student Saved!").show();
                loadAllStudents();
                loadAllStudentsForLaptopSection();
                txtName.clear();
                txtContact.clear();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Try Again!").show();
            }
        }
    }

    public void newStudentOnAction(ActionEvent actionEvent) {
        selectedStudentTm = null;
        btnStudentSave.setText("Save Student");
        txtName.clear();
        txtContact.clear();
    }

    public void btnSaveLaptopOnAction(ActionEvent actionEvent) {
        try {
            laptopBo.saveLaptop(new LaptopDto(cmbStudent.getValue(), txtLaptopBrand.getText()));
            new Alert(Alert.AlertType.INFORMATION, "Laptop Saved").show();
            loadAllLaptops();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Try Again").show();
        }
    }

    private void loadAllLaptops() throws SQLException, ClassNotFoundException {
        ObservableList<LaptopTm> tmList = FXCollections.observableArrayList();
        for (LaptopDto dto : laptopBo.findAllLaptops()) {
            Button deleteButton = new Button("Delete");
            deleteButton.setStyle("-fx-background-color: #c0392b");
            deleteButton.setTextFill(Color.color(1, 1, 1));
            LaptopTm tm = new LaptopTm(dto.getId(), dto.getBrand(), deleteButton);
            tmList.add(tm);
            deleteButton.setOnAction(e -> {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure?", ButtonType.YES, ButtonType.NO);
                Optional<ButtonType> selectedButtonData = alert.showAndWait();
                if (selectedButtonData.get().equals(ButtonType.YES)) {
                    try {
                        laptopBo.deleteLaptop(tm.getId());
                        new Alert(Alert.AlertType.INFORMATION, "Laptop Deleted!").show();
                        loadAllLaptops();
                    } catch (Exception ex) {
                        new Alert(Alert.AlertType.ERROR, "Try Again!").show();
                    }
                }
            });
        }
        tblLaptop.setItems(tmList);
    }

    public void btnSaveProgramOnAction(ActionEvent actionEvent) {
        try {
            ProgramDto dto = new ProgramDto();
            dto.setTitle(txtTitle.getText());
            dto.setCredit(Integer.parseInt(txtCredit.getText()));
            programBo.saveProgram(dto);
            new Alert(Alert.AlertType.INFORMATION, "Program Saved").show();
            loadAllPrograms();
            loadAllProgramsForRegistration();
            txtTitle.clear();
            txtCredit.clear();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Try Again").show();
        }
    }

    private void loadAllPrograms() throws SQLException, ClassNotFoundException {
        ObservableList<ProgramTm> tmList = FXCollections.observableArrayList();
        for (ProgramDto dto : programBo.findAllPrograms()) {
            Button deleteButton = new Button("Delete");
            deleteButton.setStyle("-fx-background-color: #c0392b");
            deleteButton.setTextFill(Color.color(1, 1, 1));
            ProgramTm tm = new ProgramTm(dto.getId(), dto.getTitle(), dto.getCredit(), deleteButton);
            tmList.add(tm);
            deleteButton.setOnAction(e -> {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure?", ButtonType.YES, ButtonType.NO);
                Optional<ButtonType> selectedButtonData = alert.showAndWait();
                if (selectedButtonData.get().equals(ButtonType.YES)) {
                    try {
                        programBo.deleteProgram(tm.getId());
                        new Alert(Alert.AlertType.INFORMATION, "Program Deleted!").show();
                        loadAllPrograms();
                    } catch (Exception ex) {
                        new Alert(Alert.AlertType.ERROR, "Try Again!").show();
                    }
                }
            });
        }
        tblProgram.setItems(tmList);
    }

    public void newProgramOnAction(ActionEvent actionEvent) {
        txtTitle.clear();
        txtCredit.clear();
    }

    public void newLaptopOnAction(ActionEvent actionEvent) {

    }

    public void btnRegisterOnAction(ActionEvent actionEvent) {
        try {
            programBo.register(cmbStudents.getValue(), cmbPrograms.getValue());
            new Alert(Alert.AlertType.INFORMATION, "Registration saved").show();
            loadAllRegistrations();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Try Again").show();
        }
    }

    private void loadAllRegistrations() {
        ObservableList<CustomRegistrationDto> list = FXCollections.observableArrayList(programBo.findAllRegistrations());
        tblRegistration.setItems(list);
    }
}
