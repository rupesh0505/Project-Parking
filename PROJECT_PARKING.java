import java.util.Scanner;
public class PROJECT_PARKING {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int mobile,ch,a = 0,b,c,d;
		String oname = null,proof = null,bhim,upi,vehicle = null,allotment = null,payment=null;
		System.out.println("Vehicle Type:\n");
		System.out.println("1.Cycle\n2.Bike\n3.Car\n4.Other");
		System.out.println("Choice(1-4):");
		ch=s.nextInt();
		switch(ch)
		{
		case 1:
			System.out.println("Owner Name:");
			oname=s.next();
			System.out.println("Owner ID Proof:");
			proof=s.next();
			System.out.println("Parking Amount= 50 RS");
			System.out.println("Payment Type:");
			System.out.println("1.Online\n2.Cash");
			System.out.println("Choice(1-2)");
			a=s.nextInt();
			if(a==1)
			{
				payment="Online";
				System.out.println("1.PhonePay\n2.GooglePay\n3.PayTM");
				System.out.println("Choice(1-3):");
				b=s.nextInt();
				System.out.println("1.BHIM ID\n2.UPI ID\n3.QR Code");
				c=s.nextInt();
				if(c==1)
				{
					System.out.println("Enter BHIM ID:");
					bhim=s.next();
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On First Floor");
						allotment="First Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
				else if(c==2)
				{
					System.out.println("Enter UPI ID:");
					upi=s.next();
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On First Floor");
						allotment="First Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
				else
				{
					System.out.println("Scan QR Code at Parking.");
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On First Floor");
						allotment="First Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
			}
			else
			{
				payment="Cash";
				System.out.println("Give The Cash.");
				System.out.println("Press 1 if Payment is Done.");
				System.out.println("Press 2 if Payment is Decline.");
				d=s.nextInt();
				if(d==1)
				{
					System.out.println("Payment is Successful.");
					System.out.println("Park Your Vehicle On First Floor");
					allotment="First Floor";
				}
				else
				{
					System.out.println("Payment is Declinerd.");
				}
			}
			
			break;
			
		case 2:
			System.out.println("Owner Name:");
			oname=s.next();
			System.out.println("Owner ID Proof:");
			proof=s.next();
			System.out.println("Enter Vehicle Number:");
			vehicle=s.next();
			System.out.println("Parking Amount= 100 RS\n");
			System.out.println("Payment Type:");
			System.out.println("1.Online\n2.Cash");
			System.out.println("Choice(1-2)");
			a=s.nextInt();
			if(a==1)
			{
				payment="Online";
				System.out.println("1.PhonePay\n2.GooglePay\n3.PayTM");
				System.out.println("Choice(1-3):");
				b=s.nextInt();
				System.out.println("1.BHIM ID\n2.UPI ID\n3.QR Code");
				c=s.nextInt();
				if(c==1)
				{
					System.out.println("Enter BHIM ID:");
					bhim=s.next();
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On Second Floor");
						allotment="Second Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
				else if(c==2)
				{
					System.out.println("Enter UPI ID:");
					upi=s.next();
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On second Floor");
						allotment="Second Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
				else
				{
					System.out.println("Scan QR Code at Parking.");
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On Second Floor");
						allotment="Second Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
			}
			else
			{
				payment="Cash";
				System.out.println("Give The Cash.");
				System.out.println("Press 1 if Payment is Done.");
				System.out.println("Press 2 if Payment is Decline.");
				d=s.nextInt();
				if(d==1)
				{
					System.out.println("Payment is Successful.");
					System.out.println("Park Your Vehicle On Second Floor");
					allotment="Second Floor";
				}
				else
				{
					System.out.println("Payment is Declinerd.");
				}
			}
			break;
			
		case 3:
			System.out.println("Owner Name:");
			oname=s.next();
			System.out.println("Owner ID Proof:");
			proof=s.next();
			System.out.println("Enter Vehicle Number:");
			vehicle=s.next();
			System.out.println("Parking Amount= 200 RS\n");
			System.out.println("Payment Type:");
			System.out.println("1.Online\n2.Cash");
			System.out.println("Choice(1-2)");
			a=s.nextInt();
			if(a==1)
			{
				payment="Online";
				System.out.println("1.PhonePay\n2.GooglePay\n3.PayTM");
				System.out.println("Choice(1-3):");
				b=s.nextInt();
				System.out.println("1.BHIM ID\n2.UPI ID\n3.QR Code");
				c=s.nextInt();
				if(c==1)
				{
					System.out.println("Enter BHIM ID:");
					bhim=s.next();
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On Third Floor");
						allotment="Third Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
				else if(c==2)
				{
					System.out.println("Enter UPI ID:");
					upi=s.next();
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On Third Floor");
						allotment="Third Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
				else
				{
					System.out.println("Scan QR Code at Parking.");
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On Third Floor");
						allotment="Third Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
			}
			else
			{
				payment="Cash";
				System.out.println("Give The Cash.");
				System.out.println("Press 1 if Payment is Done.");
				System.out.println("Press 2 if Payment is Decline.");
				d=s.nextInt();
				if(d==1)
				{
					System.out.println("Payment is Successful.");
					System.out.println("Park Your Vehicle On Third Floor");
					allotment="Third Floor";
				}
				else
				{
					System.out.println("Payment is Declinerd.");
				}
			}
			break;
			
		case 4:
			System.out.println("Owner Name:");
			oname=s.next();
			System.out.println("Owner ID Proof:");
			proof=s.next();
			System.out.println("Enter Vehicle Number:");
			vehicle=s.next();
			System.out.println("Parking Amount= 300 RS\n");
			System.out.println("Payment Type:");
			System.out.println("1.Online\n2.Cash");
			System.out.println("Choice(1-2)");
			a=s.nextInt();
			if(a==1)
			{
				payment="Online";
				System.out.println("1.PhonePay\n2.GooglePay\n3.PayTM");
				System.out.println("Choice(1-3):");
				b=s.nextInt();
				System.out.println("1.BHIM ID\n2.UPI ID\n3.QR Code");
				c=s.nextInt();
				if(c==1)
				{
					System.out.println("Enter BHIM ID:");
					bhim=s.next();
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On Fourth Floor");
						allotment="Fourth Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
				else if(c==2)
				{
					System.out.println("Enter UPI ID:");
					upi=s.next();
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On Fourth Floor");
						allotment="Fourth Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
				else
				{
					System.out.println("Scan QR Code at Parking.");
					System.out.println("Press 1 if Payment is Done.");
					System.out.println("Press 2 if Payment is Decline.");
					d=s.nextInt();
					if(d==1)
					{
						System.out.println("Payment is Successful.");
						System.out.println("Park Your Vehicle On Fourth Floor");
						allotment="Fourth Floor";
					}
					else
					{
						System.out.println("Payment is Declinerd.");
					}
				}
			}
			else
			{
				payment="Cash";
				System.out.println("Give The Cash.");
				System.out.println("Press 1 if Payment is Done.");
				System.out.println("Press 2 if Payment is Decline.");
				d=s.nextInt();
				if(d==1)
				{
					System.out.println("Payment is Successful.");
					System.out.println("Park Your Vehicle On Fourth Floor");
					allotment="Fourth Floor";
				}
				else
				{
					System.out.println("Payment is Declinerd.\n\n");
				}
			}
			break;
			
			default:
				System.out.println("Invalid Choice.");
		}
		System.out.println("---------------------------------------------------------------");
		System.out.println("                             SUMMARY                           ");
		System.out.println("---------------------------------------------------------------\n");
		System.out.println("OWNER NAME:"+oname);
		System.out.println("OWNER ID PROOF:"+proof);
		System.out.println("VEHICLE NUMBER:"+vehicle);
		System.out.println("MODE OF PAYMENT:"+payment);
		System.out.println("AllOTMENT FLOOR:"+allotment);
		System.out.println("---------------------------------------------------------------");
		System.out.println("                             THANK YOU                         ");
		System.out.println("---------------------------------------------------------------");
	
		}

	}

