package D4;

import android.os.Build;
import java.util.HashSet;

/* renamed from: D4.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0255c implements InterfaceC0259g {

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f3304c = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final String f3305a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3306b;

    public AbstractC0255c(String str, String str2) {
        this.f3305a = str;
        this.f3306b = str2;
        f3304c.add(this);
    }

    public abstract boolean a();

    public boolean b() {
        HashSet hashSet = AbstractC0253a.f3302a;
        String str = this.f3306b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        if (!"eng".equals(str2) && !"userdebug".equals(str2)) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(":dev");
        return hashSet.contains(sb2.toString());
    }
}
