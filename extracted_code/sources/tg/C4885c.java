package tg;

import Sh.p;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.os.Parcelable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import oj.RunnableC4532c;
import pi.AbstractC4599j;

/* renamed from: tg.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4885c implements p {

    /* renamed from: k, reason: collision with root package name */
    public static final int f55192k = (i.class.hashCode() + 43) & 65535;

    /* renamed from: l, reason: collision with root package name */
    public static final int f55193l = (i.class.hashCode() + 83) & 65535;

    /* renamed from: a, reason: collision with root package name */
    public final Activity f55194a;

    /* renamed from: e, reason: collision with root package name */
    public String f55198e;

    /* renamed from: h, reason: collision with root package name */
    public String[] f55201h;

    /* renamed from: i, reason: collision with root package name */
    public Sh.h f55202i;

    /* renamed from: j, reason: collision with root package name */
    public byte[] f55203j;

    /* renamed from: c, reason: collision with root package name */
    public boolean f55196c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f55197d = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f55199f = true;

    /* renamed from: g, reason: collision with root package name */
    public int f55200g = 20;

    /* renamed from: b, reason: collision with root package name */
    public h f55195b = null;

    public C4885c(Activity activity) {
        this.f55194a = activity;
    }

    public static ArrayList a(C4885c c4885c, Bundle bundle) {
        return Build.VERSION.SDK_INT >= 33 ? bundle.getParcelableArrayList("selectedItems", Parcelable.class) : bundle.getParcelableArrayList("selectedItems");
    }

    public final void b(boolean z5) {
        if (this.f55202i == null || this.f55198e.equals("dir")) {
            return;
        }
        new HandlerC4884b(this, Looper.getMainLooper(), z5).obtainMessage().sendToTarget();
    }

    public final void c(String str, String str2) {
        if (this.f55195b == null) {
            return;
        }
        b(false);
        this.f55195b.error(str, str2, null);
        this.f55195b = null;
    }

    public final void d(Serializable serializable) {
        b(false);
        if (this.f55195b != null) {
            if (serializable != null && !(serializable instanceof String)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) serializable).iterator();
                while (it.hasNext()) {
                    arrayList.add(((C4883a) it.next()).a());
                }
                serializable = arrayList;
            }
            this.f55195b.success(serializable);
            this.f55195b = null;
        }
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == f55193l) {
            if (i11 == -1) {
                if (intent != null) {
                    b(true);
                    Uri data = intent.getData();
                    if (data != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
                        sb2.append(File.separator);
                        Activity activity = this.f55194a;
                        sb2.append(AbstractC4599j.k(activity, data));
                        String sb3 = sb2.toString();
                        try {
                            OutputStream openOutputStream = activity.getContentResolver().openOutputStream(data);
                            if (openOutputStream != null) {
                                openOutputStream.write(this.f55203j);
                                openOutputStream.flush();
                                openOutputStream.close();
                            }
                            d(sb3);
                            return true;
                        } catch (IOException e10) {
                            c("Error while saving file", e10.getMessage());
                        }
                    }
                }
            }
            if (i11 == 0) {
                d(null);
            }
        } else if (this.f55198e != null) {
            int i12 = f55192k;
            if (i10 == i12 && i11 == -1) {
                b(true);
                new Thread(new RunnableC4532c(9, this, intent)).start();
                return true;
            }
            if (i10 == i12 && i11 == 0) {
                d(null);
                return true;
            }
            if (i10 == i12) {
                c("unknown_activity", "Unknown activity error, please fill an issue.");
            }
        }
        return false;
    }
}
