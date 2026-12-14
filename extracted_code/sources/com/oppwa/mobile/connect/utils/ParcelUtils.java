package com.oppwa.mobile.connect.utils;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/* loaded from: classes4.dex */
public class ParcelUtils {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle a(Map map, Map map2) {
        Bundle bundle = new Bundle();
        map.forEach(new g(2, bundle));
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Map map, Bundle bundle, String str) {
        map.put(str, bundle.getString(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle c(Map map, Map map2) {
        Bundle bundle = new Bundle();
        map.forEach(new g(0, bundle));
        return bundle;
    }

    public static Integer[] readIntegerArray(Parcel parcel) {
        return (Integer[]) Optional.ofNullable(parcel.readArray(Integer.class.getClassLoader())).map(new i(4)).orElse(null);
    }

    public static Map<String, Integer> readIntegerMap(Parcel parcel) {
        return (Map) Optional.ofNullable(parcel.readBundle(ParcelUtils.class.getClassLoader())).map(new i(6)).orElse(null);
    }

    public static <T extends Parcelable> Map<String, T> readParcelableMap(Parcel parcel) {
        return (Map) Optional.ofNullable(parcel.readBundle(ParcelUtils.class.getClassLoader())).map(new i(3)).orElse(null);
    }

    public static Map<String, String> readStringMap(Parcel parcel) {
        return (Map) Optional.ofNullable(parcel.readBundle(ParcelUtils.class.getClassLoader())).map(new i(2)).orElse(null);
    }

    public static void writeIntegerMap(Parcel parcel, Map<String, Integer> map) {
        parcel.writeBundle((Bundle) Optional.ofNullable(map).map(new com.oppwa.mobile.connect.payment.c(3, map)).orElse(null));
    }

    public static void writeParcelableMap(Parcel parcel, Map<String, ? extends Parcelable> map) {
        parcel.writeBundle((Bundle) Optional.ofNullable(map).map(new com.oppwa.mobile.connect.payment.c(1, map)).orElse(null));
    }

    public static void writeStringMap(Parcel parcel, Map<String, String> map) {
        parcel.writeBundle((Bundle) Optional.ofNullable(map).map(new com.oppwa.mobile.connect.payment.c(2, map)).orElse(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle b(Map map, Map map2) {
        Bundle bundle = new Bundle();
        map.forEach(new g(1, bundle));
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Bundle bundle, String str, Integer num) {
        bundle.putString(str, (String) Optional.ofNullable(num).map(new i(5)).orElse(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map c(Bundle bundle) {
        HashMap hashMap = new HashMap();
        bundle.keySet().forEach(new f(hashMap, bundle, 0));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map b(Bundle bundle) {
        HashMap hashMap = new HashMap();
        bundle.keySet().forEach(new f(hashMap, bundle, 2));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map a(Bundle bundle) {
        HashMap hashMap = new HashMap();
        bundle.keySet().forEach(new f(bundle, hashMap));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Bundle bundle, Map map, String str) {
        map.put(str, (Integer) Optional.ofNullable(bundle.getString(str)).map(new i(1)).orElse(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Map map, Bundle bundle, String str) {
        map.put(str, bundle.getParcelable(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer[] a(Object[] objArr) {
        return (Integer[]) Arrays.copyOf(objArr, objArr.length, Integer[].class);
    }
}
