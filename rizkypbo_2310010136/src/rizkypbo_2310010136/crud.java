/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rizkypbo_2310010136;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Acer
 */
public class crud {
    private String database = "pbo_2310010136";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    public Connection KoneksiDB;
    public String var_nama, var_telp, var_email, var_alamat, var_JenisRumah, var_JumlahTingkat, var_JumlahRuangan, var_LuasRumah, 
                    var_TipeInterior, var_WarnaUtama, var_desainer, Var_EmailDesainer,var_IDklien, var_NamaKlien, var_IDrumah, 
                    var_tipe, var_harga, var_metode= null;
    public boolean validasi = false;
    
    public crud (){
      try {
          Driver driverkoneksi = new com.mysql.jdbc.Driver();
          DriverManager.registerDriver(driverkoneksi);
          KoneksiDB = DriverManager.getConnection(url, username, password);
          System.out.print("Berhasil Koneksi");
      } catch (Exception e) {
          JOptionPane.showMessageDialog(null, "Terjadi ERRROR : \n"+ e.getMessage());
      }
  }
    public void loadData(JTable tabel,String sql){
      try {
            Statement perintah = KoneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();
            for(int i = 1; i <= kolom ; i++){
            model.addColumn(data.getColumnName(i));
        }
            model.getDataVector();
            model.fireTableDataChanged();
            while (ds.next()){
                Object[] baris = new Object[kolom];
                for(int j = 1; j <= kolom ; j++){
                baris[j - 1] = ds.getObject(j);
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
        } catch (Exception e) {
        }
  }
    public void simpanKlienPST(String id, String nama, String telp, String email, String alamat) {
      try {
            String checkPrimary = "SELECT * FROM data_klien WHERE IDklien='" +id+ "'";
            Statement checkData = KoneksiDB.createStatement();
            ResultSet res = checkData.executeQuery(checkPrimary);
            
            if (res.next()) {
                String isi = "nama: " + res.getString("nama")
                        + "\ntelp: " + res.getString("telp")
                        + "\nemail: " + res.getString("email")
                        + "\nalamat: " + res.getString("alamat");
                
                JOptionPane.showMessageDialog(null, "ID Klien sudah terdaftar!\n" + isi);
                
                this.validasi = true;
                this.var_nama = res.getString("nama");
                this.var_email = res.getString("email");
                this.var_telp = res.getString("telp");
                this.var_alamat = res.getString("alamat");
            }
            else {
                String sql = "INSERT INTO data_klien(idklien,nama,telp,email,alamat) VALUE (?, ?, ?, ?, ?)";
                PreparedStatement perintah = KoneksiDB.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, nama);
                perintah.setString(3, telp);
                perintah.setString(4, email);
                perintah.setString(5, alamat);
                perintah.executeUpdate();
            
                JOptionPane.showMessageDialog(null, "Berhasil disimpan!");
                
                this.validasi = false;
                this.var_nama = null;
                this.var_telp = null;
                this.var_email = null;
                this.var_alamat = null;
            }                  
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public void simpanRumahPST(String id, String JenisRumah, String JumlahTingkat, String JumlahRuangan, String LuasRumah) {
      try {
            String checkPrimary = "SELECT * FROM data_rumah WHERE IDrumah='" +id+ "'";
            Statement checkData = KoneksiDB.createStatement();
            ResultSet res = checkData.executeQuery(checkPrimary);
            
            if (res.next()) {
                String isi = "JenisRumah: " + res.getString("JenisRumah")
                        + "\nJumlahTingkat: " + res.getString("JumlahTingkat")
                        + "\nJumlahRuangan: " + res.getString("JumlahRuangan")
                        + "\nLuasRumah: " + res.getString("LuasRumah");
                
                JOptionPane.showMessageDialog(null, "ID Rumah sudah terdaftar!\n" + isi);
                
                this.validasi = true;
                this.var_JenisRumah = res.getString("JenisRumah");
                this.var_JumlahTingkat = res.getString("JumlahTingkat");
                this.var_JumlahRuangan = res.getString("JumlahRuangan");
                this.var_LuasRumah = res.getString("LuasRumah");
            }
            else {
                String sql = "INSERT INTO data_rumah(idrumah,JenisRumah,JumlahTingkat,JumlahRuangan,LuasRumah) VALUE (?, ?, ?, ?, ?)";
                PreparedStatement perintah = KoneksiDB.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, JenisRumah);
                perintah.setString(3, JumlahTingkat);
                perintah.setString(4, JumlahRuangan);
                perintah.setString(5, LuasRumah);
                perintah.executeUpdate();
            
                JOptionPane.showMessageDialog(null, "Berhasil disimpan!");
                
                this.validasi = false;
                this.var_JenisRumah = null;
                this.var_JumlahTingkat = null;
                this.var_JumlahRuangan = null;
                this.var_LuasRumah = null;
            }                  
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public void simpanPortofolioPST(String id, String TipeInterior, String WarnaUtama, String desainer, String EmailDesainer) {
      try {
            String checkPrimary = "SELECT * FROM data_portofolio WHERE IDportofolio='" +id+ "'";
            Statement checkData = KoneksiDB.createStatement();
            ResultSet res = checkData.executeQuery(checkPrimary);
            
            if (res.next()) {
                String isi = "TipeInterior: " + res.getString("TipeInterior")
                        + "\nWarnaUtama: " + res.getString("WarnaUtama")
                        + "\ndesainer: " + res.getString("desainer")
                        + "\nEmailDesainer: " + res.getString("EmailDesainer");
                
                JOptionPane.showMessageDialog(null, "ID Portofolio sudah terdaftar!\n" + isi);
                
                this.validasi = true;
                this.var_TipeInterior = res.getString("TipeInterior");
                this.var_WarnaUtama = res.getString("WarnaUtama");
                this.var_desainer = res.getString("desainer");
                this.Var_EmailDesainer= res.getString("EmailDesainer");
            }
            else {
                String sql = "INSERT INTO data_portofolio(IDportofolio,TipeInterior,WarnaUtama,desainer,EmailDesainer) VALUE (?, ?, ?, ?, ?)";
                PreparedStatement perintah = KoneksiDB.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, TipeInterior);
                perintah.setString(3, WarnaUtama);
                perintah.setString(4, desainer);
                perintah.setString(5, EmailDesainer);
                perintah.executeUpdate();
            
                JOptionPane.showMessageDialog(null, "Berhasil disimpan!");
                
                this.validasi = false;
                this.var_TipeInterior = null;
                this.var_WarnaUtama = null;
                this.var_desainer = null;
                this.Var_EmailDesainer = null;
            }                  
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public void simpanOrderPST(String id, String idklien, String nama, String idrumah, String tipe, String harga, String metode) {
      try {
            String checkPrimary = "SELECT * FROM data_order WHERE IDorder='" +id+ "'";
            Statement checkData = KoneksiDB.createStatement();
            ResultSet res = checkData.executeQuery(checkPrimary);
            
            if (res.next()) {
                String isi = "idklien: " + res.getString("IDklien")
                        + "\nnama: " + res.getString("NamaKlien")
                        + "\nidrumah: " + res.getString("IDrumah")
                        + "\ntipe: " + res.getString("TipeInterior")
                        + "\nharga: " + res.getString("HargaDesain")
                        + "\nmetode: " + res.getString("MetodePembayaran");
                
                JOptionPane.showMessageDialog(null, "ID Order sudah terdaftar!\n" + isi);
                
                this.validasi = true;
                this.var_IDklien = res.getString("IDklien");
                this.var_NamaKlien = res.getString("NamaKlien");
                this.var_IDrumah = res.getString("IDrumah");
                this.var_tipe = res.getString("TipeInterior");
                this.var_harga = res.getString("HargaDesain");
                this.var_metode = res.getString("MetodePembayaran");
            }
            else {
                String sql = "INSERT INTO data_order(IDorder,IDklien,NamaKlien,IDrumah,TipeInterior,HargaDesain,MetodePembayaran) VALUE (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement perintah = KoneksiDB.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, idklien);
                perintah.setString(3, nama);
                perintah.setString(4, idrumah);
                perintah.setString(5, tipe);
                perintah.setString(6, harga);
                perintah.setString(7, metode);
                perintah.executeUpdate();
            
                JOptionPane.showMessageDialog(null, "Berhasil disimpan!");
                
                this.validasi = false;
                this.var_IDklien = null;
                this.var_NamaKlien = null;
                this.var_IDrumah = null;
                this.var_tipe = null;
                this.var_harga = null;
                this.var_metode = null;
            }                  
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public void ubahKlienStatement(String id, String nama, String telp, String email, String alamat) {
        try {
            String sqlUbah = "UPDATE data_klien SET nama='" 
                    +nama+ "', telp='" 
                    +telp+ "', email='" 
                    +email+ "', alamat='"
                    +alamat+ "' WHERE IDklien='" 
                    +id+ "'";
            
            Statement ubah = KoneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data Berhasil Diubah ");
            
            } catch (Exception e) {   
                JOptionPane.showMessageDialog(null, e.getMessage());
            }        
        }
    
    public void ubahRumahStatement(String id, String JenisRumah, String JumlahTingkat, String JumlahRuangan, String LuasRumah) {
        try {
            String sqlUbah = "UPDATE data_rumah SET JenisRumah='" 
                    +JenisRumah+ "', JumlahTingkat='" 
                    +JumlahTingkat+ "', JumlahRuangan='" 
                    +JumlahRuangan+ "', LuasRumah='"
                    +LuasRumah+ "' WHERE IDrumah='" 
                    +id+ "'";
            
            Statement ubah = KoneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data Berhasil Diubah ");
            
            } catch (Exception e) {   
                JOptionPane.showMessageDialog(null, e.getMessage());
            }        
        }
    
    public void ubahPortofolioStatement(String id, String TipeInterior, String WarnaUtama, String desainer, String EmailDesainer) {
        try {
            String sqlUbah = "UPDATE data_portofolio SET TipeInterior='" 
                    +TipeInterior+ "', WarnaUtama='" 
                    +WarnaUtama+ "', desainer='" 
                    +desainer+ "', EmailDesainer='"
                    +EmailDesainer+ "' WHERE IDportofolio='" 
                    +id+ "'";
            
            Statement ubah = KoneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data Berhasil Diubah ");
            
            } catch (Exception e) {   
                JOptionPane.showMessageDialog(null, e.getMessage());
            }        
        }
    public void ubahOrderStatement(String id, String idklien, String nama, String idrumah, String tipe, String harga, String metode) {
        try {
            String sqlUbah = "UPDATE data_order SET IDklien='" 
                    +idklien+ "', NamaKlien='" 
                    +nama+ "', IDrumah='" 
                    +idrumah+ "', TipeInterior='"
                    +tipe+ "', HargaDesain='"
                    +harga+ "', MetodePembayaran='"
                    +metode+ "' WHERE IDklien='" 
                    +id+ "'";
            
            Statement ubah = KoneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data Berhasil Diubah ");
            
            } catch (Exception e) {   
                JOptionPane.showMessageDialog(null, e.getMessage());
            }        
        }
    public void hapusKlienPrepared(String id) {
        try {
            String sqlHapus = "DELETE FROM data_klien WHERE IDklien='" +id+ "'";
            Statement hapus = KoneksiDB.prepareStatement(sqlHapus);
            hapus.executeUpdate(sqlHapus);
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus ! ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public void hapusRumahPrepared(String id) {
        try {
            String sqlHapus = "DELETE FROM data_rumah WHERE IDrumah='" +id+ "'";
            Statement hapus = KoneksiDB.prepareStatement(sqlHapus);
            hapus.executeUpdate(sqlHapus);
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus ! ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public void hapusPortofolioPrepared(String id) {
        try {
            String sqlHapus = "DELETE FROM data_portofolio WHERE IDportofolio='" +id+ "'";
            Statement hapus = KoneksiDB.prepareStatement(sqlHapus);
            hapus.executeUpdate(sqlHapus);
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus ! ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public void hapusOrderPrepared(String id) {
        try {
            String sqlHapus = "DELETE FROM data_order WHERE IDorder='" +id+ "'";
            Statement hapus = KoneksiDB.prepareStatement(sqlHapus);
            hapus.executeUpdate(sqlHapus);
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus ! ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
