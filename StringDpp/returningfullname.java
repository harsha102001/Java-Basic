package StringDpp;

public class returningfullname 
{
    public static String returningFullName(String firstName, String lastName)
    {
        return firstName+" "+lastName;
    }

    public static char[] returningFullName(char[] firstName, char[] lastName)
    {
        char[] fullName=new char[firstName.length+lastName.length+1];
        int index=0;
        for(int i=0;i<firstName.length;i++)
        {
            fullName[index++]=firstName[i];
        }
        fullName[index++]=' ';
        for(int i=0;i<lastName.length;i++)
        {
            fullName[index++]=lastName[i];
        }
        return fullName;
    }

    public static void main(String[] args) 
    {
        String firstName="John";
        String lastName="Doe";
        System.out.println(returningFullName(firstName, lastName));

        char[] firstNameArr={'J','o','h','n'};
        char[] lastNameArr={'D','o','e'};
        System.out.println(returningFullName(firstNameArr, lastNameArr));
    }
    
}
