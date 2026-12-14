package com.oppwa.mobile.connect.utils;

import Cg.j;
import com.oppwa.mobile.connect.provider.Connect;
import java.util.Optional;

/* loaded from: classes4.dex */
public class LibraryHelper {
    public static boolean isPlayServicesWalletAvailable = a.f39959f.c();
    public static boolean isPlayServicesBaseAvailable = a.f39958e.c();
    public static boolean isCardIOAvailable = a.f39957d.c();
    public static boolean isIovationAvailable = a.f39960g.c();
    public static boolean isThreeDS2Available = a.f39962i.c();
    public static boolean isKlarnaAvailable = a.f39961h.c();
    public static boolean isSamsungPayAvailable = a.f39963j.c();
    public static boolean isAfterpayPacificAvailable = a.f39964k.c();
    public static boolean isCashAppPayAvailable = a.f39965l.c();
    public static boolean isAffirmAvailable = a.m.c();

    private static void a(StringBuilder sb2, a aVar) {
        sb2.append("  ");
        sb2.append(aVar.a());
        Optional.ofNullable(aVar.b()).ifPresent(new j(7, sb2));
        sb2.append('\n');
    }

    public static String getLibrariesInfo() {
        StringBuilder m = j0.f.m("mSDK version: ");
        m.append(Connect.getVersion());
        m.append("\n\nLibraries configuration:\n");
        for (a aVar : a.values()) {
            if (aVar.c()) {
                a(m, aVar);
            }
        }
        return m.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(StringBuilder sb2, String str) {
        sb2.append(" version: ");
        sb2.append(str);
    }
}
