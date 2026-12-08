package edu.utrgv.parking.enforcement;

import java.time.LocalDateTime;
import java.util.UUID;

public class Citation {
    private String citationId;
    private String licensePlate;
    private String lotName;

    private String violationType; 
    private double fineAmount; 
    private LocalDateTime issuedAt; 
    private boolean bootFlagged; 
    
    public Citation(String licensePlate, String lotName, String violationType, double fineAmount, LocalDateTime issuedAt, boolean bootFlagged) { 
        this.citationId = "UTRGV-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase(); 
        this.licensePlate = licensePlate; 
        this.lotName = lotName; 
        this.violationType = violationType; 
        this.fineAmount = fineAmount; 
        this.issuedAt = issuedAt; 
        this.bootFlagged = bootFlagged; 
    } 
    
    public String getCitationId() { 
        return citationId; 
    } 
    
    public String getLicensePlate() { 
        return licensePlate; 
    } 
    
    public String getLotName() { 
        return lotName; 
    } 
    
    public String getViolationType() { 
        return violationType; 
    } 
    
    public double getFineAmount() { 
        return fineAmount; 
    } 
    
    public LocalDateTime getIssuedAt() { 
        return issuedAt; 
    } 
    
    public boolean isBootFlagged() { 
        return bootFlagged; 
    } 
    
    @Override 
    public String toString() { 
        return String.format("[%s] Plate: %s | Lot: %s | %s | Fine: $%.2f%s", citationId, licensePlate, lotName, violationType, fineAmount, bootFlagged ? " [BOOT/IMMOBILIZER ORDERED]" : ""); 
    }
}