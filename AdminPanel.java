package ui;

import data.Access;
import java.util.Arrays;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.User;
import service.Auth;

public class AdminPanel extends javax.swing.JFrame {

    private Auth auth;
    private Access acc;
    private String currentUsername;
    private String currentAccessLevel;
    private boolean viewingArchived = false;

    public AdminPanel(String username, String accessLevel) {
        System.out.println("AdminPanel constructor started!");
        this.currentUsername = username;
        this.currentAccessLevel = accessLevel;
        this.auth = new Auth();
        this.acc = new Access();

        initComponents();

        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new Object[]{"User ID", "Username", "Role", "Status"}
        );
        tblUsers.setModel(model);
        TxTSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchUsers();
            }
        });

        loadUsers();
    }

    public void loadUsers() {
         DefaultTableModel model = (DefaultTableModel) tblUsers.getModel();
    model.setRowCount(0);

    User[] users = acc.getAllUsers();
    if (users == null) return;

    for (User u : users) {
        if (u == null) continue;

        
        if (!viewingArchived && !u.isArchived()) {
            model.addRow(new Object[]{
                u.getId(),
                u.getUsername(),
                u.getAccessLevel(),
                u.isBlocked() ? "Blocked" : "Active"
            });
        }

       
        if (viewingArchived && u.isArchived()) {
            model.addRow(new Object[]{
                u.getId(),
                u.getUsername(),
                u.getAccessLevel(),
                "Archived"
            });
        }
    }
    }

    // Search users
    private void searchUsers() {
        String keyword = TxTSearch.getText().toLowerCase();

        DefaultTableModel model = (DefaultTableModel) tblUsers.getModel();
        model.setRowCount(0);

        User[] users = acc.getAllUsers();

        for (int i = 0; i < users.length; i++) {
            User u = users[i];
            if (u != null) {
                if (u.getUsername().toLowerCase().contains(keyword)) {

                    Object[] row = new Object[4];
                    row[0] = u.getId();
                    row[1] = u.getUsername();
                    row[2] = u.getAccessLevel();
                    row[3] = u.isBlocked() ? "Blocked" : "Active";
                    model.addRow(row);
                }
            }
        }
    }

    private int getRoleRank(String role) {
        if (role == null) {
            return 3;
        }

        role = role.trim().toLowerCase();

        if (role.equals("admin")) {
            return 0;
        }
        if (role.equals("power_user")) {
            return 1;
        }
        if (role.equals("user")) {
            return 2;
        }

        return 3;
    }

    private void sortUsers() {
        String option = cbSort.getSelectedItem().toString();

        User[] users = acc.getAllUsers();
        if (users == null) {
            return;
        }

        for (int i = 0; i < users.length - 1; i++) {
            for (int j = 0; j < users.length - i - 1; j++) {

                User a = users[j];
                User b = users[j + 1];

                if (a == null || b == null) {
                    continue;
                }

                boolean swap = false;

                if (option.equals("Sort by Name")) {
                    if (a.getUsername().compareToIgnoreCase(b.getUsername()) > 0) {
                        swap = true;
                    }
                } else if (option.equals("Sort by Role")) {
                    int rankA = getRoleRank(a.getAccessLevel());
                    int rankB = getRoleRank(b.getAccessLevel());

                    if (rankA > rankB) {
                        swap = true;
                    }
                } else if (option.equals("Sort by Status")) {
                    int statA = a.isBlocked() ? 1 : 0;
                    int statB = b.isBlocked() ? 1 : 0;

                    if (statA > statB) {
                        swap = true;
                    }
                }

                if (swap) {
                    User temp = users[j];
                    users[j] = users[j + 1];
                    users[j + 1] = temp;
                }
            }
        }

        DefaultTableModel model = (DefaultTableModel) tblUsers.getModel();
        model.setRowCount(0);

        for (int i = 0; i < users.length; i++) {
            User u = users[i];
            if (u != null) {
                Object[] row = new Object[4];
                row[0] = u.getId();
                row[1] = u.getUsername();
                row[2] = u.getAccessLevel();
                row[3] = u.isBlocked() ? "Blocked" : "Active";
                model.addRow(row);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jRadioButtonMenuItem1 = new javax.swing.JRadioButtonMenuItem();
        topbar = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        rightbar = new javax.swing.JPanel();
        btnLogout = new javax.swing.JButton();
        mainpanel = new javax.swing.JPanel();
        filterpanel = new javax.swing.JPanel();
        TxTSearch = new javax.swing.JTextField();
        cbSort = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        sidebar = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10));
        btnAdd = new javax.swing.JButton();
        filler3 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10));
        btnBlock = new javax.swing.JButton();
        filler4 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10));
        btnUnblock = new javax.swing.JButton();
        filler5 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10));
        btnDelete = new javax.swing.JButton();
        btnToggleArchive = new javax.swing.JToggleButton();

        jRadioButtonMenuItem1.setSelected(true);
        jRadioButtonMenuItem1.setText("jRadioButtonMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Admin Panel");
        setAutoRequestFocus(false);
        setMaximumSize(new java.awt.Dimension(1000, 600));
        setMinimumSize(new java.awt.Dimension(1000, 600));
        setPreferredSize(new java.awt.Dimension(1000, 600));

        topbar.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(153, 153, 153)));
        topbar.setPreferredSize(new java.awt.Dimension(1000, 60));
        topbar.setLayout(new java.awt.BorderLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("User Management");
        jLabel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 20, 0, 0));
        topbar.add(jLabel1, java.awt.BorderLayout.CENTER);

        btnLogout.setBackground(new java.awt.Color(220, 80, 80));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.setBorder(null);
        btnLogout.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout rightbarLayout = new javax.swing.GroupLayout(rightbar);
        rightbar.setLayout(rightbarLayout);
        rightbarLayout.setHorizontalGroup(
            rightbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 133, Short.MAX_VALUE)
            .addGroup(rightbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, rightbarLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        rightbarLayout.setVerticalGroup(
            rightbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 63, Short.MAX_VALUE)
            .addGroup(rightbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, rightbarLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap()))
        );

        topbar.add(rightbar, java.awt.BorderLayout.LINE_END);

        getContentPane().add(topbar, java.awt.BorderLayout.PAGE_START);

        mainpanel.setBackground(new java.awt.Color(245, 247, 250));
        mainpanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainpanel.setLayout(new java.awt.BorderLayout());

        filterpanel.setBackground(new java.awt.Color(245, 247, 250));

        TxTSearch.setText("Search user…");

        cbSort.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort by Name", "Sort by Role", "Sort by Status" }));
        cbSort.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbSortActionPerformed(evt);
            }
        });

        jScrollPane2.setMaximumSize(new java.awt.Dimension(0, 0));
        jScrollPane2.setMinimumSize(new java.awt.Dimension(0, 0));
        jScrollPane2.setPreferredSize(new java.awt.Dimension(750, 400));

        tblUsers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tblUsers.setMaximumSize(new java.awt.Dimension(750, 400));
        tblUsers.setMinimumSize(new java.awt.Dimension(750, 400));
        tblUsers.setPreferredSize(new java.awt.Dimension(750, 400));
        tblUsers.setRequestFocusEnabled(false);
        tblUsers.setRowHeight(28);
        jScrollPane2.setViewportView(tblUsers);

        javax.swing.GroupLayout filterpanelLayout = new javax.swing.GroupLayout(filterpanel);
        filterpanel.setLayout(filterpanelLayout);
        filterpanelLayout.setHorizontalGroup(
            filterpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(filterpanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(filterpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(filterpanelLayout.createSequentialGroup()
                        .addComponent(TxTSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cbSort, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        filterpanelLayout.setVerticalGroup(
            filterpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(filterpanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(filterpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TxTSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbSort, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        mainpanel.add(filterpanel, java.awt.BorderLayout.PAGE_START);

        jLabel3.setFont(new java.awt.Font("Arial", 2, 13)); // NOI18N
        jLabel3.setText("Select a user to Block, Unblock, Delete (Archive), or Edit");
        jLabel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        mainpanel.add(jLabel3, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(mainpanel, java.awt.BorderLayout.CENTER);

        sidebar.setBackground(new java.awt.Color(32, 40, 55));
        sidebar.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 15, 20, 15));
        sidebar.setPreferredSize(new java.awt.Dimension(200, 600));
        sidebar.setVerifyInputWhenFocusTarget(false);
        sidebar.setLayout(new javax.swing.BoxLayout(sidebar, javax.swing.BoxLayout.Y_AXIS));

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel2.setText("ADMIN ACTIONS");
        jLabel2.setToolTipText("");
        sidebar.add(jLabel2);
        sidebar.add(filler1);

        btnAdd.setBackground(new java.awt.Color(70, 130, 255));
        btnAdd.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnAdd.setText("Add User");
        btnAdd.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnAdd.setBorderPainted(false);
        btnAdd.setFocusPainted(false);
        btnAdd.setMaximumSize(new java.awt.Dimension(190, 40));
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        sidebar.add(btnAdd);
        sidebar.add(filler3);

        btnBlock.setBackground(new java.awt.Color(70, 130, 255));
        btnBlock.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnBlock.setText("Block User");
        btnBlock.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnBlock.setFocusPainted(false);
        btnBlock.setMaximumSize(new java.awt.Dimension(190, 40));
        btnBlock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBlockActionPerformed(evt);
            }
        });
        sidebar.add(btnBlock);
        sidebar.add(filler4);

        btnUnblock.setBackground(new java.awt.Color(70, 130, 255));
        btnUnblock.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnUnblock.setText("Unblock User");
        btnUnblock.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnUnblock.setFocusPainted(false);
        btnUnblock.setMaximumSize(new java.awt.Dimension(190, 40));
        btnUnblock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUnblockActionPerformed(evt);
            }
        });
        sidebar.add(btnUnblock);
        sidebar.add(filler5);

        btnDelete.setBackground(new java.awt.Color(220, 80, 80));
        btnDelete.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnDelete.setText("Delete(Archive)");
        btnDelete.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnDelete.setFocusPainted(false);
        btnDelete.setMaximumSize(new java.awt.Dimension(190, 40));
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        sidebar.add(btnDelete);

        btnToggleArchive.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnToggleArchive.setText("Show Archive");
        btnToggleArchive.setMaximumSize(new java.awt.Dimension(190, 40));
        btnToggleArchive.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnToggleArchiveActionPerformed(evt);
            }
        });
        sidebar.add(btnToggleArchive);

        getContentPane().add(sidebar, java.awt.BorderLayout.LINE_START);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        Access access = new Access();
        User adminUser = access.getUser(currentUsername);

        if (adminUser != null) {
            adminUser.setLoggedIn(false);
            access.updateUser(adminUser);
        }

        new LogIn().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String username = JOptionPane.showInputDialog(this, "Enter username for new user:");
        if (username == null || username.trim().equals("")) {
            return;
        }

        String password = JOptionPane.showInputDialog(this, "Enter password for new user:");
        if (password == null || password.trim().equals("")) {
            return;
        }

        String[] roles = {"USER", "POWER_USER", "ADMIN"};
        String role = (String) JOptionPane.showInputDialog(this, "Select access level:", "Role",
                JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]);
        if (role == null) {
            return;
        }

        acc.addUser(username, password, role);
        loadUsers();
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnBlockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBlockActionPerformed

        int row = tblUsers.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a user to block.");
            return;
        }

        int userId = (int) tblUsers.getValueAt(row, 0);
        acc.blockUser(userId);
        loadUsers();

    }//GEN-LAST:event_btnBlockActionPerformed

    private void btnUnblockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUnblockActionPerformed
        int row = tblUsers.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a user to unblock.");
            return;
        }

        int userId = (int) tblUsers.getValueAt(row, 0);
        acc.unblockUser(userId);
        loadUsers();
    }//GEN-LAST:event_btnUnblockActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = tblUsers.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a user to archive.");
            return;
        }

        int userId = (int) tblUsers.getValueAt(row, 0);
        acc.archiveUser(userId);
        loadUsers();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void cbSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbSortActionPerformed
        sortUsers();
    }//GEN-LAST:event_cbSortActionPerformed

    private void btnToggleArchiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnToggleArchiveActionPerformed
    viewingArchived = !viewingArchived;

    if (viewingArchived) {
        btnToggleArchive.setText("View Active Users");
    } else {
        btnToggleArchive.setText("View Archived Users");
    }

    loadUsers(); 
    }//GEN-LAST:event_btnToggleArchiveActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AdminPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        String username = "admin";
        String accessLevel = "ADMIN";
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminPanel(username, accessLevel).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TxTSearch;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBlock;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnLogout;
    private javax.swing.JToggleButton btnToggleArchive;
    private javax.swing.JButton btnUnblock;
    private javax.swing.JComboBox<String> cbSort;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler3;
    private javax.swing.Box.Filler filler4;
    private javax.swing.Box.Filler filler5;
    private javax.swing.JPanel filterpanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JRadioButtonMenuItem jRadioButtonMenuItem1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel mainpanel;
    private javax.swing.JPanel rightbar;
    private javax.swing.JPanel sidebar;
    private javax.swing.JTable tblUsers;
    private javax.swing.JPanel topbar;
    // End of variables declaration//GEN-END:variables
}
