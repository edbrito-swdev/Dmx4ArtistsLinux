package com.jaysonh.dmx4artists;

public class PathFinder
{
   String getLibraryPath()
   {
      String res = System.getProperty("java.class.path");

      String [] comps;
      
      int os = new SystemValidator().checkOS();
      System.out.println("[Dmx4Artists] Class Path: " + res);
      System.out.println("[Dmx4Artists] Detected OS: " + os);
      // if osx then need to split by :
      // if win then need to split by ;
      if(os == SystemValidator.OS_OSX ||  os == SystemValidator.OS_LINUX)
      {
    	  comps = res.split(":");
      }else if(os == SystemValidator.OS_WIN)
      {
    	  comps = res.split(";");
      }else
      {
    	  comps = null; //empty 
      }

      String dmxLibPath = "";
      if (comps == null || comps.length == 0) {
          System.out.println("[Dmx4Artists] No libraries found");
          return "";
      }

      boolean foundLibPath = false;
      for(int i = 0; i < comps.length && !foundLibPath;i++)
      {
          System.out.println("[Dmx4Artists] Path: " + comps[i]);
          if( comps[i].contains("Dmx4Artists")) {
              String [] paths =comps[i].split("Dmx4ArtistsLinux");

              if(os == SystemValidator.OS_OSX)
              {
                  dmxLibPath = paths[0] + "Dmx4ArtistsLinux/dependencies/osx/" + osxLib;
              }else if(os == SystemValidator.OS_WIN)
              {
                  dmxLibPath = paths[0] + "Dmx4ArtistsLinux/dependencies/win/" + winLib;
              } else if (os == SystemValidator.OS_LINUX) {
                  dmxLibPath = paths[0] + "Dmx4ArtistsLinux/dependencies/linux/" + linuxLib;
              }
              System.out.println("found path: " + dmxLibPath);
              foundLibPath = true;
            }
          }

          return dmxLibPath;
  }

  private String linuxLib = "libftd2xx.so.1.4.27";
  private String osxLib = "libftd2xx.1.4.24.dylib";
  private String winLib = "ftd2xx.dll";
}