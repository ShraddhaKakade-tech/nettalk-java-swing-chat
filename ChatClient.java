import java.io.*;
import java.net.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class ChatClient
{
    JFrame fobj;
    JTextArea taobj;
    JTextField tfobj;
    JButton bobj;
    JLabel lobj;

    Socket sobj;
    PrintStream pobj;
    BufferedReader bobj1;

    public ChatClient()
    {
        fobj = new JFrame("NetTalk Swing - Client");
        fobj.setSize(420, 520);
        fobj.setLayout(new BorderLayout(5, 5));
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lobj = new JLabel(" Status: Waiting to connect...");
        fobj.add(lobj, BorderLayout.NORTH);

        taobj = new JTextArea();
        taobj.setEditable(false);
        taobj.setLineWrap(true);
        taobj.setWrapStyleWord(true);

        JScrollPane spobj = new JScrollPane(taobj);
        fobj.add(spobj, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 0));
        tfobj = new JTextField();
        bobj = new JButton("Send");
        bottomPanel.add(tfobj, BorderLayout.CENTER);
        bottomPanel.add(bobj, BorderLayout.EAST);
        fobj.add(bottomPanel, BorderLayout.SOUTH);

        bobj.addActionListener(e -> sendMessage());
        tfobj.addActionListener(e -> sendMessage());

        fobj.setVisible(true);
    }

    public void sendMessage()
    {
        String msg = tfobj.getText().trim();

        if (msg.isEmpty())
        {
            return;
        }

        if (pobj != null)
        {
            pobj.println(msg);
        }

        taobj.append("Me : " + msg + "\n");
        writeLog("Me : " + msg);
        tfobj.setText("");

        if (msg.equalsIgnoreCase("end"))
        {
            try
            {
                if (pobj != null) pobj.close();
                if (bobj1 != null) bobj1.close();
                if (sobj != null) sobj.close();
            }
            catch (Exception eobj)
            {
                System.out.println(eobj);
            }
            System.exit(0);
        }
    }

    public void writeLog(String msg)
    {
        try
        {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timestamp = LocalDateTime.now().format(dtf);

            FileWriter fwobj = new FileWriter("NetTalk_ClientLog.txt", true);
            fwobj.write("[" + timestamp + "] " + msg + "\n");
            fwobj.close();
        }
        catch (Exception eobj)
        {
            System.out.println(eobj);
        }
    }

    public void startNetworking()
    {
        try
        {
            sobj = new Socket("localhost", 5100);
            lobj.setText(" Status: Connected to NetTalk Server");

            pobj = new PrintStream(sobj.getOutputStream());
            bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));

            Thread receiverThread = new Thread(() -> {
                try
                {
                    String str;
                    while ((str = bobj1.readLine()) != null)
                    {
                        String receivedMsg = str;
                        SwingUtilities.invokeLater(() -> taobj.append("Server : " + receivedMsg + "\n"));
                        writeLog("Server : " + receivedMsg);
                    }
                    lobj.setText(" Status: Server disconnected");
                }
                catch (Exception eobj)
                {
                    lobj.setText(" Status: Connection closed");
                }
            });
            receiverThread.start();
        }
        catch (Exception eobj)
        {
            lobj.setText(" Status: Failed to connect to server");
            System.out.println(eobj);
        }
    }

    public static void main(String A[])
    {
        ChatClient cobj = new ChatClient();
        cobj.startNetworking();
    }
}
