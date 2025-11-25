/*
*                 *
* *             * *
* * *         * * *
* * * *     * * * *
* * * * * * * * * *
* * * * * * * * * *
* * * *     * * * *
* * *         * * *
* *             * *
*                 *

*/




class ButterflyPattern
{
	public static void main(String[]args)
	{
		for(int row=1;row<=5; row++)
			{
				for(int col=1; col<=row; col++)
					      {
						System.out.print("* ");
						}       
	                                     	for(int c=1; c<=2*(5-row);c++)
						    {
							System.out.print("  ");
						    }
						     for(int k=1;k<=row;k++)
						    {
							System.out.print("* ");
						    }
						System.out.println();

			}
		for(int row=5;row>=1; row--)
	                {
			           for(int col=1; col<=row; col++)
					    {
						System.out.print("* ");
				           }      

                                       for(int c=1; c<=2*(5-row);c++)
					 {
						System.out.print("  ");
					 }
				   for(int k=1;k<=row;k++)
					 {
						System.out.print("* ");
				         }
				System.out.println();

                    }
     }
           		
	
}