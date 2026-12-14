package p4;

import Ad.F;
import Bd.i;
import Rh.J;
import android.content.Context;
import android.content.SharedPreferences;
import g0.AbstractC3328c;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import nc.J0;
import od.AbstractC4497b;
import od.AbstractC4508m;
import od.InterfaceC4496a;
import od.InterfaceC4498c;
import pd.AbstractC4580a;
import pd.C4583d;
import pd.f;
import sd.AbstractC4800a;
import vd.k;
import vd.l;
import y.C5264g;

/* renamed from: p4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SharedPreferencesC4562b implements SharedPreferences {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f53828a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f53829b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final String f53830c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4496a f53831d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC4498c f53832e;

    public SharedPreferencesC4562b(String str, SharedPreferences sharedPreferences, InterfaceC4496a interfaceC4496a, InterfaceC4498c interfaceC4498c) {
        this.f53830c = str;
        this.f53828a = sharedPreferences;
        this.f53831d = interfaceC4496a;
        this.f53832e = interfaceC4498c;
    }

    public static SharedPreferencesC4562b a(Context context, String str, String str2) {
        J l10;
        J l11;
        int i10 = td.a.f55173a;
        AbstractC4508m.g(new td.c());
        if (!AbstractC4800a.a()) {
            int i11 = 8;
            AbstractC4508m.e(new f(F.class, new k[]{new C4583d(i11, InterfaceC4498c.class)}, i11), true);
        }
        AbstractC4580a.a();
        Context applicationContext = context.getApplicationContext();
        l lVar = new l();
        AbstractC3328c.a(1);
        lVar.f56810e = AbstractC4497b.a("AES256_SIV");
        lVar.q(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str);
        String str3 = "android-keystore://" + str2;
        if (!str3.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        lVar.f56806a = str3;
        J0 d7 = lVar.d();
        synchronized (d7) {
            l10 = ((J0) d7.f52359b).l();
        }
        l lVar2 = new l();
        AbstractC3328c.a(1);
        lVar2.f56810e = AbstractC4497b.a("AES256_GCM");
        lVar2.q(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str);
        String str4 = "android-keystore://" + str2;
        if (!str4.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        lVar2.f56806a = str4;
        J0 d8 = lVar2.d();
        synchronized (d8) {
            l11 = ((J0) d8.f52359b).l();
        }
        return new SharedPreferencesC4562b(str, applicationContext.getSharedPreferences(str, 0), (InterfaceC4496a) l11.e0(InterfaceC4496a.class), (InterfaceC4498c) l10.e0(InterfaceC4498c.class));
    }

    public static boolean d(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    public final String b(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(i.b(this.f53832e.a(str.getBytes(StandardCharsets.UTF_8), this.f53830c.getBytes())), "US-ASCII");
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not encrypt key. " + e11.getMessage(), e11);
        }
    }

    public final Object c(String str) {
        String str2;
        if (d(str)) {
            throw new SecurityException(j0.f.h(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String b7 = b(str);
            String string = this.f53828a.getString(b7, null);
            if (string != null) {
                byte[] a2 = i.a(string);
                InterfaceC4496a interfaceC4496a = this.f53831d;
                Charset charset = StandardCharsets.UTF_8;
                ByteBuffer wrap = ByteBuffer.wrap(interfaceC4496a.b(a2, b7.getBytes(charset)));
                wrap.position(0);
                int i10 = wrap.getInt();
                int i11 = 1;
                if (i10 != 0) {
                    int i12 = 2;
                    if (i10 != 1) {
                        i11 = 3;
                        if (i10 != 2) {
                            i12 = 4;
                            if (i10 != 3) {
                                i11 = 5;
                                if (i10 != 4) {
                                    i11 = i10 != 5 ? 0 : 6;
                                }
                            }
                        }
                    }
                    i11 = i12;
                }
                if (i11 == 0) {
                    throw new SecurityException("Unknown type ID for encrypted pref value: " + i10);
                }
                int d7 = AbstractC3328c.d(i11);
                if (d7 == 0) {
                    int i13 = wrap.getInt();
                    ByteBuffer slice = wrap.slice();
                    wrap.limit(i13);
                    String charBuffer = charset.decode(slice).toString();
                    if (!charBuffer.equals("__NULL__")) {
                        return charBuffer;
                    }
                } else {
                    if (d7 != 1) {
                        if (d7 == 2) {
                            return Integer.valueOf(wrap.getInt());
                        }
                        if (d7 == 3) {
                            return Long.valueOf(wrap.getLong());
                        }
                        if (d7 == 4) {
                            return Float.valueOf(wrap.getFloat());
                        }
                        if (d7 == 5) {
                            return Boolean.valueOf(wrap.get() != 0);
                        }
                        switch (i11) {
                            case 1:
                                str2 = "STRING";
                                break;
                            case 2:
                                str2 = "STRING_SET";
                                break;
                            case 3:
                                str2 = "INT";
                                break;
                            case 4:
                                str2 = "LONG";
                                break;
                            case 5:
                                str2 = "FLOAT";
                                break;
                            case 6:
                                str2 = "BOOLEAN";
                                break;
                            default:
                                str2 = "null";
                                break;
                        }
                        throw new SecurityException("Unhandled type for encrypted pref value: ".concat(str2));
                    }
                    C5264g c5264g = new C5264g(0);
                    while (wrap.hasRemaining()) {
                        int i14 = wrap.getInt();
                        ByteBuffer slice2 = wrap.slice();
                        slice2.limit(i14);
                        wrap.position(wrap.position() + i14);
                        c5264g.add(StandardCharsets.UTF_8.decode(slice2).toString());
                    }
                    if (c5264g.f57923c != 1 || !"__NULL__".equals(c5264g.f57922b[0])) {
                        return c5264g;
                    }
                }
            }
            return null;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not decrypt value. " + e10.getMessage(), e10);
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (d(str)) {
            throw new SecurityException(j0.f.h(str, " is a reserved key for the encryption keyset."));
        }
        return this.f53828a.contains(b(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC4561a(this, this.f53828a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : this.f53828a.getAll().entrySet()) {
            if (!d(entry.getKey())) {
                try {
                    String str = new String(this.f53832e.b(i.a(entry.getKey()), this.f53830c.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    hashMap.put(str, c(str));
                } catch (GeneralSecurityException e10) {
                    throw new SecurityException("Could not decrypt key. " + e10.getMessage(), e10);
                }
            }
        }
        return hashMap;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z5) {
        Object c2 = c(str);
        return (c2 == null || !(c2 instanceof Boolean)) ? z5 : ((Boolean) c2).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f6) {
        Object c2 = c(str);
        return (c2 == null || !(c2 instanceof Float)) ? f6 : ((Float) c2).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i10) {
        Object c2 = c(str);
        return (c2 == null || !(c2 instanceof Integer)) ? i10 : ((Integer) c2).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j10) {
        Object c2 = c(str);
        return (c2 == null || !(c2 instanceof Long)) ? j10 : ((Long) c2).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object c2 = c(str);
        return (c2 == null || !(c2 instanceof String)) ? str2 : (String) c2;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Object c2 = c(str);
        Set c5264g = c2 instanceof Set ? (Set) c2 : new C5264g(0);
        return c5264g.size() > 0 ? c5264g : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f53829b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f53829b.remove(onSharedPreferenceChangeListener);
    }
}
