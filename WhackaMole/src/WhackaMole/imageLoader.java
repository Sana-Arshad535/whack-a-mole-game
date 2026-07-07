package WhackaMole;
import javax.swing.*;
import java.awt.*;
public class imageLoader {
	//imageIcons
	ImageIcon mole1;
	ImageIcon mole2;
	ImageIcon mole3;
	//resizing icons
	public ImageIcon resizeImage(String path){
	    ImageIcon icon = new ImageIcon(path);
	    Image img = icon.getImage();

	    Image resize = img.getScaledInstance(
	            200,
	            200,
	            Image.SCALE_SMOOTH);

	    return new ImageIcon(resize);
	}
	//constructor
imageLoader(){
     loadImages();
}
public void loadImages(){
 mole1=resizeImage(getImagePath("mole1.jpg"));
 mole2=resizeImage(getImagePath("mole2.jpg"));
 mole3=resizeImage(getImagePath("mole3.jpg"));
}

public String getImagePath(String fileName) {
    java.io.File srcPath = new java.io.File("src/Images/" + fileName);
    if(srcPath.exists()) {
        return "src/Images/" + fileName;
    } else {
        return "bin/Images/" + fileName;
    }
}
public ImageIcon getMoleIcon1()	{
	return mole1;
}
public ImageIcon getMoleIcon2()	{
	return mole2;
}
public ImageIcon getMoleIcon3()	{
	return mole3;
}
public ImageIcon getRandomMole() {
	int random=(int)(Math.random()*3);
	if(random==0)
		return mole1;
	else if(random==1)
	    return mole2;
    else 
	    return mole3;
	
	    }
}
