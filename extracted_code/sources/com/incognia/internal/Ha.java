package com.incognia.internal;

import android.os.SystemClock;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Ha {
    public Ha(W6 w6) {
    }

    public final zhK W(CellInfo cellInfo) {
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
            YQT yqt = YQT.f36785b;
            int cid = cellIdentity.getCid();
            int lac = cellIdentity.getLac();
            int dbm = cellSignalStrength.getDbm();
            long b7 = b(cellInfoGsm);
            CnH cnH = CnH.f35271b;
            return new zhK(yqt, cid, lac, dbm, b7, CnH.b(cnH, 28, 0, 2) ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), CnH.b(cnH, 28, 0, 2) ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()));
        }
        if (cellInfo instanceof CellInfoLte) {
            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
            CellIdentityLte cellIdentity2 = cellInfoLte.getCellIdentity();
            CellSignalStrengthLte cellSignalStrength2 = cellInfoLte.getCellSignalStrength();
            t3i t3iVar = t3i.f38144b;
            int ci2 = cellIdentity2.getCi();
            int tac = cellIdentity2.getTac();
            int dbm2 = cellSignalStrength2.getDbm();
            long b8 = b(cellInfoLte);
            CnH cnH2 = CnH.f35271b;
            return new zhK(t3iVar, ci2, tac, dbm2, b8, CnH.b(cnH2, 28, 0, 2) ? cellIdentity2.getMccString() : String.valueOf(cellIdentity2.getMcc()), CnH.b(cnH2, 28, 0, 2) ? cellIdentity2.getMncString() : String.valueOf(cellIdentity2.getMnc()));
        }
        if (!(cellInfo instanceof CellInfoWcdma)) {
            return null;
        }
        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
        CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
        CellSignalStrengthWcdma cellSignalStrength3 = cellInfoWcdma.getCellSignalStrength();
        Da0 da0 = Da0.f35323b;
        int cid2 = cellIdentity3.getCid();
        int lac2 = cellIdentity3.getLac();
        int dbm3 = cellSignalStrength3.getDbm();
        long b10 = b(cellInfoWcdma);
        CnH cnH3 = CnH.f35271b;
        return new zhK(da0, cid2, lac2, dbm3, b10, CnH.b(cnH3, 28, 0, 2) ? cellIdentity3.getMccString() : String.valueOf(cellIdentity3.getMcc()), CnH.b(cnH3, 28, 0, 2) ? cellIdentity3.getMncString() : String.valueOf(cellIdentity3.getMnc()));
    }

    public final long b(CellInfo cellInfo) {
        return (System.currentTimeMillis() + (CnH.b(CnH.f35271b, 30, 0, 2) ? cellInfo.getTimestampMillis() : TimeUnit.NANOSECONDS.toMillis(cellInfo.getTimeStamp()))) - SystemClock.elapsedRealtime();
    }
}
