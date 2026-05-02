package project0;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class MartyrJFx extends Application {
													//Declare nodes:
	MyList<Martyr> martyrsList;
														
	Text text;										
	Button btAdd, btDelete, btSearch, btDisplay, btLoad;
	TextField tfAdd, tfDelete, tfSearch, tfDisplay;
	Label lblAdd, lblDelete, lblSearch, lblDisplay, lblLoad, lblResult;
	RadioButton age,gender,date;
	ToggleGroup group;

	@Override
	public void start(Stage primaryStage) {

		martyrsList = new MyList<>(16); //----------> Create an array of martyrs.

                                          
		text = new Text("Project# 0");    //--------------> Create text and put it in the top of borderPane.
		text.setFont(Font.font("Times New Roman", FontWeight.NORMAL, 40));
		StackPane pane1 = new StackPane();
		pane1.getChildren().add(text);

		// ----------------------------------------------------------------

		VBox pane2_1 = new VBox(10);           //--------------------------> Create Add&delete buttons with its properties and put it in the left of borderPane.
		pane2_1.setAlignment(Pos.CENTER);
		pane2_1.setPadding(new Insets(14, 14, 14, 14));
		pane2_1.setStyle("-fx-Border-color: RED");
		lblAdd = new Label("Insert a new martyr\n(----,--,-----,----,--)");
		lblAdd.setFont(Font.font("Times New Roman", FontWeight.NORMAL, 20));
		btAdd = new Button("Add");
		tfAdd = new TextField();
		pane2_1.getChildren().addAll(lblAdd, tfAdd, btAdd);

		VBox pane2_2 = new VBox(10);
		pane2_2.setAlignment(Pos.CENTER);
		pane2_2.setPadding(new Insets(14, 14, 14, 14));
		pane2_2.setStyle("-fx-Border-color: RED");
		lblDelete = new Label("Delete a martyr by name");
		lblDelete.setFont(Font.font("Times New Roman", FontWeight.NORMAL, 20));
		btDelete = new Button("Delete");
		tfDelete = new TextField();
		pane2_2.getChildren().addAll(lblDelete, tfDelete, btDelete);

		VBox pane2 = new VBox(150);
		pane2.setAlignment(Pos.CENTER);
		pane2.getChildren().addAll(pane2_1, pane2_2);

		// ----------------------------------------------------------------

		VBox pane3_1 = new VBox(10);     //--------------------------> Create Search&Display buttons with its properties and put it in the right of borderPane.
		pane3_1.setAlignment(Pos.CENTER);
		pane3_1.setPadding(new Insets(14, 14, 14, 14));
		pane3_1.setStyle("-fx-Border-color: RED");
		lblSearch = new Label("Search a martyr by name");
		lblSearch.setFont(Font.font("Times New Roman", FontWeight.NORMAL, 20));
		btSearch = new Button("Search");
		tfSearch = new TextField();
		pane3_1.getChildren().addAll(lblSearch, tfSearch, btSearch);

		VBox pane3_2 = new VBox(10);
		pane3_2.setAlignment(Pos.CENTER);
		pane3_2.setPadding(new Insets(14, 14, 14, 14));
		pane3_2.setStyle("-fx-Border-color: RED");
		lblDisplay = new Label("Display number of martyrs by");
		lblDisplay.setFont(Font.font("Times New Roman", FontWeight.NORMAL, 20));
		tfDisplay = new TextField();
		tfDisplay.setEditable(false);
		btDisplay = new Button("Display");
		HBox rb=new HBox(10);
		rb.setAlignment(Pos.CENTER);
		age=new RadioButton("Age");
		gender=new RadioButton("Gender");
		date=new RadioButton("Date");
		group=new ToggleGroup();
		group.getToggles().addAll(age,gender,date);
		rb.getChildren().addAll(age,gender,date);
		pane3_2.getChildren().addAll(lblDisplay, rb, tfDisplay, btDisplay);

		VBox pane3 = new VBox(150);
		pane3.setAlignment(Pos.CENTER);
		pane3.getChildren().addAll(pane3_1, pane3_2);

		// ----------------------------------------------------------------

		VBox pane4 = new VBox(10);     //--------------------------> Create Load buttons to load the file with its properties and put it in the bottom of borderPane.
		pane4.setAlignment(Pos.CENTER);
		pane4.setPadding(new Insets(14, 14, 14, 14));
		pane4.setStyle("-fx-Border-color: RED");
		btLoad = new Button("Load");
		lblLoad = new Label("Load file here (.csv Or .txt): ");
		lblLoad.setFont(Font.font("Times New Roman", FontWeight.NORMAL, 20));
		Label lblPath=new Label();
		lblPath.setFont(Font.font("Times New Roman", FontWeight.NORMAL, 20));
		pane4.getChildren().addAll(lblLoad, btLoad, lblPath);

		// ----------------------------------------------------------------

		StackPane pane5 = new StackPane();  //--------------------------> Create a label result to display the result of operation and put it in the center of borderPane.
		lblResult = new Label();
		lblResult.setFont(Font.font("Times New Roman", FontWeight.NORMAL, 20));
		pane5.getChildren().addAll(lblResult);
		
		// ----------------------------------------------------------------

		BorderPane base = new BorderPane();   //--------------------------> Create the borderPane and put in it all previous panes.
		base.setPadding(new Insets(14, 14, 14, 14));
		base.setTop(pane1);
		base.setLeft(pane2);
		base.setRight(pane3);
		base.setBottom(pane4);
		base.setCenter(pane5);

		// ----------------------------------------------------------------

		btAdd.setOnAction(e -> {

			System.out.println("Add button clicked !\n");

			String inf[] = tfAdd.getText().split(",");
			Martyr martyr = new Martyr(inf[0], inf[1], inf[2], inf[3], inf[4]);

			if (martyrsList.find(martyr) == -1) {

				martyrsList.add(martyr);
				lblResult.setText( "Added successfully !\n"+"Name: "+inf[0]+ "\nAge: " + inf[1]+ "\nEvent Location: "
						+inf[2]+ "\nDate of Death: " + inf[3]
						+ "\nGender: " + inf[4]);
				tfAdd.clear();
				
				 

			} else {

				lblResult.setText("This name is already exist !");
				tfAdd.clear();
			}

		});

		btDelete.setOnAction(e -> {

			System.out.println("Delete button clicked !\n");
			Martyr martyr = new Martyr(tfDelete.getText(), "", "", "", "");

			if (martyrsList.delete(martyr) == true) {

				lblResult.setText("Delete successfully !");
				martyrsList.traverse();
				tfDelete.clear();
			} else {

				lblResult.setText("This name is not found to delete !");
				tfDelete.clear();
			}
		});

		btSearch.setOnAction(e -> {

			System.out.println("Search button clicked !\n");
			Martyr martyr = new Martyr(tfSearch.getText(), "", "", "", "");

			int index = martyrsList.find(martyr);

			if (index == -1) {

				lblResult.setText("This martyr is not found !!");
				tfSearch.clear();
			} else {

				lblResult.setText("Name: "+martyrsList.get(index).getName() + "\nAge: " + martyrsList.get(index).getAge() + "\nEvent Location: "
						+ martyrsList.get(index).getEventLocation() + "\nDate of Death: " + martyrsList.get(index).getDateOfDeath()
						+ "\nGender: " + martyrsList.get(index).getGender());

				tfSearch.clear();
			}

		});

		
		FileChooser fileChooser = new FileChooser();

		btLoad.setOnAction(e -> {
										// FileChooser:
			fileChooser.setTitle("Open File");  //Title for FileChooser.
			fileChooser.setInitialDirectory(new File("C:\\")); // Enter the which it start search from.
			fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Excel file", "*.csv"), new FileChooser.ExtensionFilter("Text file", "*.txt")); // Enter the files you can load.
			File selectedFile = fileChooser.showOpenDialog(primaryStage);// Create file object and put in it the file which we chose;

			try {

				Scanner sc = new Scanner(selectedFile);  // Read from the file we chosen and add the martyrs in the list.
				
				while (sc.hasNextLine()) {

					String row[] = sc.nextLine().split(",");
					String name = row[0];
					String age = row[1];
					String eventLocaion = row[2];
					String dateOfDeath = row[3];
					String gender = row[4];

					Martyr martyr = new Martyr(name, age, eventLocaion, dateOfDeath, gender);

					if (martyrsList.find(martyr) == -1) {

						martyrsList.add(martyr);
						
					} else {

						System.out.println("This martyr is already exist !\n");
					}

				}
				
				
				lblResult.setText("Load File successfully !");
				lblPath.setText(selectedFile.getPath());
			} catch (FileNotFoundException e1) {

				e1.printStackTrace();
			}

		});
		
		age.setOnAction(e-> {
			
			tfDisplay.setEditable(true);
		});
		
		gender.setOnAction(e-> {
			
			tfDisplay.setEditable(true);
		});
		
		date.setOnAction(e-> {
			
			tfDisplay.setEditable(true);
		});

		btDisplay.setOnAction(e-> {
			
			if (age.isSelected()) {
				
				String ages=tfDisplay.getText();
				int countM=0;
				for (int i=0;i<martyrsList.count;i++) {
					
					if (martyrsList.get(i).getAge().equalsIgnoreCase(ages)) {
						
						countM++;
					}
				}
				lblResult.setText("The number of martyrs in age= '"+tfDisplay.getText()+"' is "+countM);
				tfDisplay.clear();
			}
			
			if (gender.isSelected()) {
				
				String genders=tfDisplay.getText();
				int countM=0;
				for (int i=0;i<martyrsList.count;i++) {
					
					if (martyrsList.get(i).getGender().equalsIgnoreCase(genders)) {
						
						countM++;
					}
				}
				lblResult.setText("The number of martyrs in gender= '"+tfDisplay.getText()+"' is "+countM);
				tfDisplay.clear();
			}
			
			if (date.isSelected()) {
				
				String dates=tfDisplay.getText();
				int countM=0;
				for (int i=0;i<martyrsList.count;i++) {
					
					if (martyrsList.get(i).getDateOfDeath().equalsIgnoreCase(dates)) {
						
						countM++;
					}
				}
				lblResult.setText("The number of martyrs in date= '"+tfDisplay.getText()+"' is "+countM);
				tfDisplay.clear();
			}
		});

		Scene scene = new Scene(base, 1200, 600);
		primaryStage.setTitle("Labs-DataStructure");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	public static void main(String[] args) {

		launch(args);
	}

}
