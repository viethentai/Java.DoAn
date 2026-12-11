package gui;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class frmTraCuuSinhVien extends javax.swing.JFrame {
    
    private static final String TAT_CA = "Tất cả";
    private final javax.swing.table.DefaultTableModel model;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmTraCuuSinhVien.class.getName());

    public frmTraCuuSinhVien() {
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);   // Bị ghi đè bởi Design, xem ghi chú
        initComponents();
        setLocationRelativeTo(null);
        model = new javax.swing.table.DefaultTableModel(
                new Object[]{"Mã sinh viên", "Họ sinh viên", "Tên sinh viên", "Khoa", "Lần thi", "Điểm"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tblSinhVien.setModel(model);

        // Ô từ khóa: Enter cũng tìm kiếm
        txtTuKhoa.addActionListener(e -> timKiem());
    }
    
    private void loadCboTieuChi() {
        javax.swing.DefaultComboBoxModel<String> cbm = new javax.swing.DefaultComboBoxModel<>();
        cbm.addElement(TAT_CA);
        String sql = "SELECT MaKhoa FROM Khoa ORDER BY MaKhoa";
        try (java.sql.Connection con = dal.DBConnection.getConnection();
             java.sql.PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {
            while (rs.next()) cbm.addElement(rs.getString(1));
        } catch (java.sql.SQLException ex) {
            showError(ex);
        }
        cboTieuChi.setModel(cbm);
        cboTieuChi.setSelectedIndex(0);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTieuDe = new javax.swing.JLabel();
        btnThoat = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSinhVien = new javax.swing.JTable();
        cboTieuChi = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtTuKhoa = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTieuDe.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(51, 51, 255));
        lblTieuDe.setText("TRA CỨU SINH VIÊN THEO KHOA");

        btnThoat.setText("Thoát");
        btnThoat.addActionListener(this::btnThoatActionPerformed);

        jLabel2.setText("Tiêu chí: ");

        jLabel3.setText("Danh Sách Sinh Viên: ");

        tblSinhVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã sinh viên", "Họ sinh viên", "Tên sinh viên", "Khoa", "Lần thi", "Điểm"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblSinhVien);

        cboTieuChi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã sinh viên", "Họ sinh viên", "Tên sinh viên", "Khoa", "Lần thi", "Điểm" }));
        cboTieuChi.addActionListener(this::cboTieuChiActionPerformed);

        jLabel4.setText("Từ Khoa: ");

        btnTimKiem.setText("Tìm Kiếm");
        btnTimKiem.addActionListener(this::btnTimKiemActionPerformed);

        btnLamMoi.setText("Làm Mới");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTieuDe)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(149, 149, 149)
                        .addComponent(btnThoat)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(77, 77, 77)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTimKiem)
                        .addGap(18, 18, 18)
                        .addComponent(btnLamMoi))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cboTieuChi, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(74, 74, 74)
                        .addComponent(jLabel4)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTuKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(75, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTieuDe)
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cboTieuChi, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtTuKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTimKiem)
                    .addComponent(btnLamMoi))
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 381, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btnThoat)
                .addGap(21, 21, 21))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThoatActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnThoatActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        txtTuKhoa.setText("");
        cboTieuChi.setSelectedIndex(0);
        model.setRowCount(0);
        txtTuKhoa.requestFocus();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        timKiem();
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void cboTieuChiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTieuChiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboTieuChiActionPerformed
    
    private void timKiem() {
        model.setRowCount(0);

        String tuKhoa = txtTuKhoa.getText().trim();
        String sql = "SELECT s.MaSinhVien, s.HoSinhVien, s.TenSinhVien, s.MaKhoa, kq.LanThi, kq.Diem "
                   + "FROM SinhVien s LEFT JOIN KetQua kq ON s.MaSinhVien = kq.MaSinhVien ";
        if (!tuKhoa.isEmpty()) {
            sql += "WHERE " + cotTimKiem() + " LIKE ? ";
        }
        sql += "ORDER BY s.MaSinhVien, kq.LanThi";

        try (java.sql.Connection con = dal.DBConnection.getConnection();
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

            if (!tuKhoa.isEmpty()) {
                ps.setString(1, "%" + tuKhoa + "%");
            }
            try (java.sql.ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("MaSinhVien"),
                        rs.getString("HoSinhVien"),
                        rs.getString("TenSinhVien"),
                        rs.getString("MaKhoa"),
                        rs.getString("LanThi"),
                        rs.getString("Diem")
                    });
                }
            }
        } catch (java.sql.SQLException ex) {
            showError(ex);
        }

        if (model.getRowCount() == 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Không tìm thấy sinh viên phù hợp.");
        }
    }

    // Trả về tên cột SQL tương ứng với mục đang chọn trong cboTieuChi.
    // Chỉ trả về chuỗi cố định trong code, không ghép dữ liệu người dùng vào SQL.
    private String cotTimKiem() {
        String tieuChi = (String) cboTieuChi.getSelectedItem();
        if (tieuChi == null) return "s.MaSinhVien";
        switch (tieuChi) {
            case "Họ sinh viên":  return "s.HoSinhVien";
            case "Tên sinh viên": return "s.TenSinhVien";
            case "Khoa":          return "s.MaKhoa";
            case "Lần thi":       return "CAST(kq.LanThi AS NVARCHAR(20))";
            case "Điểm":          return "CAST(kq.Diem AS NVARCHAR(20))";
            default:              return "s.MaSinhVien";
        }
    }

    private void showError(java.sql.SQLException ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Lỗi CSDL: " + ex.getMessage());
    }
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new frmTraCuuSinhVien().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThoat;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JComboBox<String> cboTieuChi;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JTable tblSinhVien;
    private javax.swing.JTextField txtTuKhoa;
    // End of variables declaration//GEN-END:variables
}
