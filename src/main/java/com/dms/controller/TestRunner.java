package com.dms.controller;

import java.io.StringReader;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.CharacterData;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import ecfws.EcfSWS;
import ecfws.EcfSWS_Service;
import ecfws.Ecfreq;
import ecfws.EcfreqResponse;
import ecfws.Exception_Exception;

public class TestRunner {

	public static void main(String[] args) throws MalformedURLException, Exception_Exception {
		/*final String endpoint="https://www.dataaccess.com/webservicesserver/numberconversion.wso";
		
		final URL url=URI.create(endpoint).toURL();
		
		final NumberConversion service=new NumberConversion(url);
		
		final NumberConversionSoapType port =service.getPort(NumberConversionSoapType.class);
		
		System.out.println(port.numberToDollars(BigDecimal.valueOf(15.99)));*/
		
/*final String endpoint="https://dr.shcilestamp.com:443/SecfDHWS/EcfSWS";
		
		final URL url=URI.create(endpoint).toURL();*/
		
		final EcfSWS_Service service=new EcfSWS_Service();
		
		final EcfSWS port =service.getEcfSWSPort();
		
		
		
		/* String reqDtls=port.ecfreq("upcourtus1","shcil@456",
				"<ECFWTXN><TXNHDR><MSGVER>ECFSHCIL001</MSGVER><MSGTP>CERTRQ</MSGTP><SENDTM></SENDTM>"
				+ "</TXNHDR><CERTRQDTL><RCPTNO>UPCT1013C2259K910</RCPTNO></CERTRQDTL></ECFWTXN>");*/
		 
		 
		 try
         {
			 
                 String reqDtls = port.ecfreq("ecfnicsws","96563666E69637377739","<ECFWTXN><TXNHDR><MSGVER>ECFSHCIL001</MSGVER><MSGTP>CERTRQ</MSGTP><SENDTM></SENDTM></TXNHDR><CERTRQDTL><RCPTNO>UPCT2551C2212P436</RCPTNO></CERTRQDTL></ECFWTXN>");
             System.out.println("<b>reqDtls : </b>"+reqDtls);
             
             DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
             InputSource is = new InputSource();
             is.setCharacterStream(new StringReader(reqDtls));

             Document doc = db.parse(is);
             NodeList nodes = doc.getElementsByTagName("ECFWTXN");

             for (int i = 0; i < nodes.getLength(); i++) {
               Element element = (Element) nodes.item(i);

               NodeList name = element.getElementsByTagName("STATUS");
               Element line = (Element) name.item(0);
               System.out.println("STATUS: " + getCharacterDataFromElement(line));

               NodeList title = element.getElementsByTagName("CFAMT");
               line = (Element) title.item(0);
               System.out.println("CFAMT: " + getCharacterDataFromElement(line));
               
               NodeList DTISSUE = element.getElementsByTagName("DTISSUE");
               line = (Element) DTISSUE.item(0);
               System.out.println("DTISSUE: " + getCharacterDataFromElement(line));
             }
             
             /*JAXBContext jaxbContext = JAXBContext.newInstance(Object[].class);
             Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

             StringReader reader = new StringReader(reqDtls);
             Object[] person =  (Object[])unmarshaller.unmarshal(reader);*/
             
       
             String lock=port.ecflock("ecfnicsws", "96563666E69637377739", 
            		 "<ECFWTXN> <TXNHDR> <MSGVER>ECFSHCIL001</MSGVER> <MSGTP>LOCKRQ</MSGTP> <SENDTM>2018081414:11:50</SENDTM>"
            		 + " <LCKUSR>upcourtus1</LCKUSR> <LCKBYNAME>Sushant Kumar</LCKBYNAME> <DIRNO>2089768902</DIRNO> <CERTTOT>1</CERTTOT> </TXNHDR> <LOCKTXN> <LOCKRQDTL> "
            		 + "<SRNO>1</SRNO> <RCPTNO>UPCT2551C2212P436</RCPTNO> <DIRYEAR>2022</DIRYEAR> </LOCKRQDTL> </LOCKTXN> </ECFWTXN>");
             System.out.println("<b>lock : </b>"+lock);
         }
         catch(Exception ExWs)
         {
        	 System.out.println("WS Error : "+ExWs.toString());
         }
		
		/*System.out.println(reqDtls);*/
		
		
		
	}
	
	 public static String getCharacterDataFromElement(Element e) {
		    Node child = e.getFirstChild();
		    if (child instanceof CharacterData) {
		      CharacterData cd = (CharacterData) child;
		      return cd.getData();
		    }
		    return "";
		  }
		
	
}
