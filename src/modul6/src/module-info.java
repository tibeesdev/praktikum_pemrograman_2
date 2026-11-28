module modul6 {
	requires javafx.controls;
	requires javafx.fxml;
	requires javafx.base;
	requires jdk.compiler;

	opens application to javafx.graphics, javafx.fxml, javafx.base;
	exports application;
}