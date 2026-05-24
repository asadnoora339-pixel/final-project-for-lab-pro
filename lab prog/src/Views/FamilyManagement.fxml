<?import javafx.geometry.Insets?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<BorderPane prefHeight="750.0"
            prefWidth="1050.0"
            xmlns="http://javafx.com/javafx/17"
            xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="Controllers.FamilyManagementController">

    <top>
        <MenuBar>
            <menus>
                <Menu text="File">
                    <items>
                        <MenuItem text="Back" onAction="#goBack"/>
                        <MenuItem text="🚪 Exit" onAction="#exitSystem"/>
                    </items>
                </Menu>

                <Menu text="Format">
                    <items>
                        <Menu text="Font Size">
                            <items>
                                <MenuItem text="Small" onAction="#smallFont"/>
                                <MenuItem text="Medium" onAction="#mediumFont"/>
                                <MenuItem text="Large" onAction="#largeFont"/>
                            </items>
                        </Menu>

                        <Menu text="Font Family">
                            <items>
                                <MenuItem text="Arial" onAction="#arialFont"/>
                                <MenuItem text="Tahoma" onAction="#tahomaFont"/>
                                <MenuItem text="Verdana" onAction="#verdanaFont"/>
                            </items>
                        </Menu>

                        <SeparatorMenuItem/>
                        <MenuItem text="Dark Theme" onAction="#darkTheme"/>
                        <MenuItem text="Light Theme" onAction="#lightTheme"/>
                    </items>
                </Menu>

                <Menu text="Help">
                    <items>
                        <MenuItem text="ℹ About App" onAction="#aboutApp"/>
                    </items>
                </Menu>
            </menus>
        </MenuBar>
    </top>

    <center>
        <VBox fx:id="rootBox" spacing="15">
            <padding>
                <Insets top="20" right="20" bottom="20" left="20"/>
            </padding>

            <Label text="FAMILY MANAGEMENT" styleClass="title-label"/>

            <GridPane hgap="15" vgap="15">
                <Label text="Head Name:" GridPane.rowIndex="0" GridPane.columnIndex="0"/>
                <TextField fx:id="txtHeadName" GridPane.rowIndex="0" GridPane.columnIndex="1"/>

                <Label text="National ID:" GridPane.rowIndex="0" GridPane.columnIndex="2"/>
                <TextField fx:id="txtNationalId" GridPane.rowIndex="0" GridPane.columnIndex="3"/>

                <Label text="Phone:" GridPane.rowIndex="1" GridPane.columnIndex="0"/>
                <TextField fx:id="txtPhone" GridPane.rowIndex="1" GridPane.columnIndex="1"/>

                <Label text="Location:" GridPane.rowIndex="1" GridPane.columnIndex="2"/>
                <TextField fx:id="txtLocation" GridPane.rowIndex="1" GridPane.columnIndex="3"/>

                <Label text="Family Size:" GridPane.rowIndex="2" GridPane.columnIndex="0"/>
                <TextField fx:id="txtFamilySize" GridPane.rowIndex="2" GridPane.columnIndex="1"/>

                <Label text="Vulnerability:" GridPane.rowIndex="2" GridPane.columnIndex="2"/>
                <ComboBox fx:id="cmbVulnerability" prefWidth="180" GridPane.rowIndex="2" GridPane.columnIndex="3"/>

                <Label text="Registration Date:" GridPane.rowIndex="3" GridPane.columnIndex="0"/>
                <DatePicker fx:id="dpRegistrationDate" GridPane.rowIndex="3" GridPane.columnIndex="1"/>
            </GridPane>

            <HBox spacing="10">
                <Button text="Add" onAction="#addFamily"/>
                <Button text="Update" onAction="#updateFamily"/>
                <Button text="Delete" onAction="#deleteFamily"/>
                <Button text="Reset" onAction="#resetFields"/>
                <Button text="Show / Refresh" onAction="#loadFamilies"/>
            </HBox>

            <TableView fx:id="tableFamilies" prefHeight="450"/>
        </VBox>
    </center>
</BorderPane>