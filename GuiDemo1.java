import java.awt.*;
import java.awt.event.*;
import java.sql.*;
class RecordGui implements ActionListener{
	Label l1,l2,l3,l4,l5;
	TextField t1,t2,t3,t4;
	Button btn1,btn2,btn3;
	Frame f1;
	RecordGui(){
		f1=new Frame();
		f1.setSize(1000,1000);
		
		l1=new Label("Enter enrollment no");
		t1=new TextField();
		
		l2=new Label("Enter name of candidate");
		t2=new TextField();
		
		l3=new Label("Enter course name");
		t3=new TextField();
		
		l4=new Label("Enter fee");
		t4=new TextField();
		
		
		btn1=new Button("AddRecord");
		btn2=new Button("Exit");
		btn3=new Button("Clear");
		
		l5=new Label("");
		
		f1.add(l1);
		f1.add(t1);
		
		f1.add(l2);
		f1.add(t2);
		
		f1.add(l3);
		f1.add(t3);
		
		f1.add(l4);
		f1.add(t4);
		
		f1.add(btn1);
		f1.add(btn2);
		f1.add(btn3);
		
		f1.add(l5);
		f1.setLayout(null);
		
		l1.setBounds(100,100,100,30);
		t1.setBounds(220,100,100,30);
		
		l2.setBounds(100,150,100,30);
		t2.setBounds(220,150,100,30);
		
		l3.setBounds(100,200,100,30);
		t3.setBounds(220,200,100,30);
		
		l4.setBounds(100,250,100,30);
		t4.setBounds(220,250,100,30);
		
		btn1.setBounds(100,300,100,30);
		btn2.setBounds(100,350,100,30);
		btn3.setBounds(100,400,100,30);
		
		l5.setBounds(120,450,200,30);
		
		
		f1.setVisible(true);
		
		btn1.addActionListener(this);
		btn2.addActionListener(this);
		btn3.addActionListener(this);
		
	
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource()==btn1){
			int eno=Integer.parseInt(t1.getText());
			String name=t2.getText();
			String course=t3.getText();
			int fee=Integer.parseInt(t4.getText());
			try{
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con=DriverManager.getConnection("jdbc:mysql://localhost/class?user=root&password=shruti");
				String qry="insert into candidate values(?,?,?,?)";
				PreparedStatement ps=con.prepareStatement(qry);
				ps.setInt(1,eno);
				ps.setString(2,name);
				ps.setString(3,course);
				ps.setInt(4,fee);
				int a=ps.executeUpdate();
				l5.setText("record added");
			}
		    catch(Exception ex){
				System.out.println(ex);
			
		}
	}
			
		
		if(e.getSource()==btn2){
			System.exit(0);
			
		}
		if(e.getSource()==btn3){
			t1.setText("");
			t2.setText("");
			t3.setText("");
			t4.setText("");
			l5.setText("");
			
		}
		
	}

}
class GuiDemo1{
	public static void main(String ar[]){
		new RecordGui();
	}
}
