package D4;

import A0.M;
import C2.P;
import K2.C0536a;
import K2.C0537b;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import e0.C3130o0;
import hd.J;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ld.C4153b;
import z0.C5365c;
import z2.C5379e;

/* renamed from: D4.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0258f {
    public static C0537b a(AudioManager audioManager, C5379e c5379e) {
        List<AudioProfile> directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(c5379e.a());
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(new C4153b(new int[]{12})));
        for (int i10 = 0; i10 < directProfilesForAttributes.size(); i10++) {
            AudioProfile audioProfile = directProfilesForAttributes.get(i10);
            if (audioProfile.getEncapsulationType() != 1) {
                int format = audioProfile.getFormat();
                if (P.M(format) || C0537b.f8970e.containsKey(Integer.valueOf(format))) {
                    if (hashMap.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) hashMap.get(Integer.valueOf(format));
                        set.getClass();
                        Set set2 = set;
                        int[] channelMasks = audioProfile.getChannelMasks();
                        set2.addAll(channelMasks.length == 0 ? Collections.EMPTY_LIST : new C4153b(channelMasks));
                    } else {
                        Integer valueOf = Integer.valueOf(format);
                        int[] channelMasks2 = audioProfile.getChannelMasks();
                        hashMap.put(valueOf, new HashSet(channelMasks2.length == 0 ? Collections.EMPTY_LIST : new C4153b(channelMasks2)));
                    }
                }
            }
        }
        hd.E z5 = J.z();
        for (Map.Entry entry : hashMap.entrySet()) {
            z5.b(new C0536a(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new C0537b(z5.g());
    }

    public static AudioDeviceInfo b(AudioManager audioManager, C5379e c5379e) {
        audioManager.getClass();
        List<AudioDeviceInfo> audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(c5379e.a());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return audioDevicesForAttributes.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.checkout.address.model.AddressEditState c(android.content.Intent r11) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D4.AbstractC0258f.c(android.content.Intent):com.checkout.address.model.AddressEditState");
    }

    public static int d(ei.e eVar) {
        Long l10 = eVar.f44135c;
        int i10 = Build.VERSION.SDK_INT;
        int pickImagesMaxLimit = (i10 >= 33 || (i10 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) ? MediaStore.getPickImagesMaxLimit() : Integer.MAX_VALUE;
        return (l10 == null || l10.longValue() >= ((long) pickImagesMaxLimit)) ? pickImagesMaxLimit : Math.toIntExact(l10.longValue());
    }

    public static int e() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33 && (i10 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
            return Integer.MAX_VALUE;
        }
        return MediaStore.getPickImagesMaxLimit();
    }

    public static ServiceInfo f(PackageManager packageManager, ComponentName componentName, PackageManager.ComponentInfoFlags componentInfoFlags) {
        return packageManager.getServiceInfo(componentName, componentInfoFlags);
    }

    public static String g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static final void i(u1.r rVar, C3130o0 c3130o0) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (c3130o0 == null || (findOnBackInvokedDispatcher = rVar.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, c3130o0);
    }

    public static final void j(u1.r rVar, C3130o0 c3130o0) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (c3130o0 == null || (findOnBackInvokedDispatcher = rVar.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(c3130o0);
    }

    public static boolean k(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return Arrays.asList((Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(4096L)) : packageManager.getPackageInfo(context.getPackageName(), 4096)).requestedPermissions).contains("android.permission.CAMERA");
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static PackageManager.ComponentInfoFlags l() {
        return PackageManager.ComponentInfoFlags.of(640L);
    }

    public static final void m(CursorAnchorInfo.Builder builder, C5365c c5365c) {
        builder.setEditorBoundsInfo(new EditorBoundsInfo.Builder().setEditorBounds(M.w(c5365c)).setHandwritingBounds(M.w(c5365c)).build());
    }

    public static final void n(CursorAnchorInfo.Builder builder, C5365c c5365c) {
        builder.setEditorBoundsInfo(new EditorBoundsInfo.Builder().setEditorBounds(M.w(c5365c)).setHandwritingBounds(M.w(c5365c)).build());
    }

    public static void o(InputMethodManager inputMethodManager, View view) {
        inputMethodManager.startStylusHandwriting(view);
    }
}
