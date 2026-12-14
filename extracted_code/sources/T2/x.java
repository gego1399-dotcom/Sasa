package T2;

import C2.AbstractC0209b;
import C2.AbstractC0211d;
import Hh.H;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Pair;
import hd.E;
import hd.J;
import hd.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f15641a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            Collections.sort(arrayList, new t(0, new i()));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((o) arrayList.get(0)).f15548a)) {
            return;
        }
        arrayList.add((o) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i10, int i11) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i10;
        codecProfileLevel.level = i11;
        return codecProfileLevel;
    }

    public static String c(androidx.media3.common.b bVar) {
        Pair c2;
        String str = bVar.n;
        String str2 = bVar.n;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str2) && (c2 = AbstractC0211d.c(bVar)) != null) {
            int intValue = ((Integer) c2.first).intValue();
            if (intValue == 16 || intValue == 256) {
                return "video/hevc";
            }
            if (intValue == 512) {
                return "video/avc";
            }
            if (intValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str2)) {
            return "video/hevc";
        }
        return null;
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static synchronized List e(String str, boolean z5, boolean z6) {
        synchronized (x.class) {
            try {
                u uVar = new u(str, z5, z6);
                HashMap hashMap = f15641a;
                List list = (List) hashMap.get(uVar);
                if (list != null) {
                    return list;
                }
                ArrayList f6 = f(uVar, new H(z5, z6, str.equals("video/mv-hevc")));
                if (z5) {
                    f6.isEmpty();
                }
                a(str, f6);
                J D10 = J.D(f6);
                hashMap.put(uVar, D10);
                return D10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ArrayList f(u uVar, H h6) {
        int i10;
        String d7;
        String str;
        u uVar2 = uVar;
        int i11 = h6.f6531b;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = uVar2.f15638a;
            boolean z5 = uVar2.f15639b;
            if (((MediaCodecInfo[]) h6.f6532c) == null) {
                h6.f6532c = new MediaCodecList(i11).getCodecInfos();
            }
            int length = ((MediaCodecInfo[]) h6.f6532c).length;
            int i12 = 0;
            while (i12 < length) {
                if (((MediaCodecInfo[]) h6.f6532c) == null) {
                    h6.f6532c = new MediaCodecList(i11).getCodecInfos();
                }
                MediaCodecInfo mediaCodecInfo = ((MediaCodecInfo[]) h6.f6532c)[i12];
                int i13 = Build.VERSION.SDK_INT;
                if (i13 < 29 || !mediaCodecInfo.isAlias()) {
                    int i14 = i12;
                    String name = mediaCodecInfo.getName();
                    if (!mediaCodecInfo.isEncoder() && (d7 = d(mediaCodecInfo, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(d7);
                            boolean isFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                            boolean isFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                            boolean z6 = uVar2.f15640c;
                            if ((z6 || !isFeatureRequired) && (!z6 || isFeatureSupported)) {
                                boolean isFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                boolean isFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                if ((z5 || !isFeatureRequired2) && (!z5 || isFeatureSupported2)) {
                                    boolean z10 = true;
                                    boolean isHardwareAccelerated = i13 >= 29 ? mediaCodecInfo.isHardwareAccelerated() : !h(mediaCodecInfo, str2);
                                    i10 = i14;
                                    boolean h10 = h(mediaCodecInfo, str2);
                                    boolean z11 = isHardwareAccelerated;
                                    if (i13 >= 29) {
                                        z10 = mediaCodecInfo.isVendor();
                                    } else {
                                        String C02 = za.f.C0(mediaCodecInfo.getName());
                                        if (C02.startsWith("omx.google.") || C02.startsWith("c2.android.") || C02.startsWith("c2.google.")) {
                                            z10 = false;
                                        }
                                    }
                                    if (z5 != isFeatureSupported2) {
                                        continue;
                                    } else {
                                        str = d7;
                                        try {
                                            arrayList.add(o.i(name, str2, str, capabilitiesForType, z11, h10, z10, false));
                                        } catch (Exception e10) {
                                            e = e10;
                                            AbstractC0209b.c("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                    }
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            str = d7;
                        }
                    }
                    i10 = i14;
                } else {
                    i10 = i12;
                }
                i12 = i10 + 1;
                uVar2 = uVar;
            }
            return arrayList;
        } catch (Exception e12) {
            throw new v(e12);
        }
    }

    public static l0 g(i iVar, androidx.media3.common.b bVar, boolean z5, boolean z6) {
        List a2 = iVar.a(bVar.n, z5, z6);
        String c2 = c(bVar);
        List a10 = c2 == null ? l0.f46302e : iVar.a(c2, z5, z6);
        E z10 = J.z();
        z10.d(a2);
        z10.d(a10);
        return z10.g();
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (z2.E.k(str)) {
            return true;
        }
        String C02 = za.f.C0(mediaCodecInfo.getName());
        if (C02.startsWith("arc.")) {
            return false;
        }
        if (C02.startsWith("omx.google.") || C02.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((C02.startsWith("omx.sec.") && C02.contains(".sw.")) || C02.equals("omx.qcom.video.decoder.hevcswvdec") || C02.startsWith("c2.android.") || C02.startsWith("c2.google.")) {
            return true;
        }
        return (C02.startsWith("omx.") || C02.startsWith("c2.")) ? false : true;
    }
}
