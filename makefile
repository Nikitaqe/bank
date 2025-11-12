all:
	javac -cp "lib/*" src/*.java
v:
	java -cp "src;lib/*" SQLiteViewer
w:
	java -cp "src;lib/*" SimpleBankLogin

test:
	javac -cp "lib/*" AbsolutePositionWindow.java
	java AbsolutePositionWindow