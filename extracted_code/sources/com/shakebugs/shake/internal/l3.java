package com.shakebugs.shake.internal;

import android.content.Context;
import com.shakebugs.shake.internal.domain.models.Permission;
import com.shakebugs.shake.internal.domain.models.deviceinfo.DeviceInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class l3 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f40796a;

    /* renamed from: b, reason: collision with root package name */
    private final DeviceInfo f40797b;

    public l3(Context context, DeviceInfo deviceInfo) {
        this.f40796a = context;
        this.f40797b = deviceInfo;
    }

    private void b(File file) {
        C2723b2.a(a4.a(this.f40796a), file, false);
    }

    public File a(String str) {
        try {
            File a2 = k3.a(this.f40796a, str);
            File file = new File(this.f40796a.getCacheDir(), "logs.txt");
            File file2 = new File(this.f40796a.getCacheDir(), "info.txt");
            a(file2);
            b(file);
            ya.a(new String[]{file2.getAbsolutePath(), file.getAbsolutePath()}, a2.getAbsolutePath());
            return a2;
        } catch (Exception unused) {
            d4.a("Could not create internal crash report");
            return null;
        }
    }

    private void a(File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
            outputStreamWriter.append((CharSequence) a());
            outputStreamWriter.close();
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    private StringBuilder a() {
        StringBuilder m = j0.f.m("DEVICE INFO\nApplication ID: ");
        m.append(this.f40797b.getPackageName());
        m.append("\nDevice: ");
        m.append(this.f40797b.getDevice());
        m.append("\nLocale: ");
        m.append(this.f40797b.getLocale());
        m.append("\nNetwork type: ");
        m.append(this.f40797b.getNetworkType());
        m.append("\nOs Version: ");
        m.append(this.f40797b.getOSVersion());
        m.append("\nScreen Width: ");
        m.append(this.f40797b.getScreenWidth());
        m.append("\nScreen Height: ");
        m.append(this.f40797b.getScreenHeight());
        m.append("\nAvailable Memory: ");
        m.append(this.f40797b.getAvailableMemory());
        m.append("MB\nUsed Memory: ");
        m.append(this.f40797b.getUsedMemory());
        m.append("MB\nAvailable Disk Space: ");
        m.append(this.f40797b.getAvailableDiskSpace());
        m.append("MB\nUsed Disk Space: ");
        m.append(this.f40797b.getUsedDiskSpace());
        m.append("MB\nUsed App Memory: ");
        m.append(this.f40797b.getAppUsedMemory());
        m.append("MB\nPermissions: \n");
        Iterator<Permission> it = this.f40797b.getPermissions().iterator();
        while (it.hasNext()) {
            Permission next = it.next();
            m.append(next.getName());
            m.append(" ");
            m.append(next.getState());
            m.append("\n");
        }
        return m;
    }
}
