package B3;

import Rh.C;
import androidx.room.I;
import com.huawei.hms.framework.common.ContainerUtils;
import z2.C5372A;
import z2.InterfaceC5374C;
import za.f;

/* loaded from: classes3.dex */
public final class a implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final String f1481a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1482b;

    public a(String str, String str2) {
        this.f1481a = f.D0(str);
        this.f1482b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // z2.InterfaceC5374C
    public final void b(C5372A c5372a) {
        String str = this.f1481a;
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    c2 = 0;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    c2 = 1;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    c2 = 2;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c2 = 3;
                    break;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c2 = 4;
                    break;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c2 = 5;
                    break;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c2 = 6;
                    break;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    c2 = 7;
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c2 = '\t';
                    break;
                }
                break;
        }
        String str2 = this.f1482b;
        switch (c2) {
            case 0:
                Integer T12 = I.T1(str2);
                if (T12 != null) {
                    c5372a.f58720i = T12;
                    break;
                }
                break;
            case 1:
                Integer T13 = I.T1(str2);
                if (T13 != null) {
                    c5372a.f58730v = T13;
                    break;
                }
                break;
            case 2:
                Integer T14 = I.T1(str2);
                if (T14 != null) {
                    c5372a.f58719h = T14;
                    break;
                }
                break;
            case 3:
                c5372a.f58714c = str2;
                break;
            case 4:
                c5372a.f58731w = str2;
                break;
            case 5:
                c5372a.f58712a = str2;
                break;
            case 6:
                c5372a.f58716e = str2;
                break;
            case 7:
                Integer T15 = I.T1(str2);
                if (T15 != null) {
                    c5372a.u = T15;
                    break;
                }
                break;
            case '\b':
                c5372a.f58715d = str2;
                break;
            case '\t':
                c5372a.f58713b = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f1481a.equals(aVar.f1481a) && this.f1482b.equals(aVar.f1482b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1482b.hashCode() + C.e(527, 31, this.f1481a);
    }

    public final String toString() {
        return "VC: " + this.f1481a + ContainerUtils.KEY_VALUE_DELIMITER + this.f1482b;
    }
}
