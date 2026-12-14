package p4;

import Bd.i;
import android.content.SharedPreferences;
import android.util.Pair;
import j0.f;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import y.C5264g;

/* renamed from: p4.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class SharedPreferencesEditorC4561a implements SharedPreferences.Editor {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferencesC4562b f53824a;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences.Editor f53825b;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f53827d = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f53826c = new CopyOnWriteArrayList();

    public SharedPreferencesEditorC4561a(SharedPreferencesC4562b sharedPreferencesC4562b, SharedPreferences.Editor editor) {
        this.f53824a = sharedPreferencesC4562b;
        this.f53825b = editor;
    }

    public final void a() {
        if (this.f53827d.getAndSet(false)) {
            SharedPreferencesC4562b sharedPreferencesC4562b = this.f53824a;
            for (String str : ((HashMap) sharedPreferencesC4562b.getAll()).keySet()) {
                if (!this.f53826c.contains(str) && !SharedPreferencesC4562b.d(str)) {
                    this.f53825b.remove(sharedPreferencesC4562b.b(str));
                }
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        a();
        this.f53825b.apply();
        b();
        this.f53826c.clear();
    }

    public final void b() {
        SharedPreferencesC4562b sharedPreferencesC4562b = this.f53824a;
        Iterator it = sharedPreferencesC4562b.f53829b.iterator();
        while (it.hasNext()) {
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) it.next();
            Iterator it2 = this.f53826c.iterator();
            while (it2.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC4562b, (String) it2.next());
            }
        }
    }

    public final void c(String str, byte[] bArr) {
        SharedPreferencesC4562b sharedPreferencesC4562b = this.f53824a;
        sharedPreferencesC4562b.getClass();
        if (SharedPreferencesC4562b.d(str)) {
            throw new SecurityException(f.h(str, " is a reserved key for the encryption keyset."));
        }
        this.f53826c.add(str);
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String b7 = sharedPreferencesC4562b.b(str);
            try {
                Pair pair = new Pair(b7, new String(i.b(sharedPreferencesC4562b.f53831d.a(bArr, b7.getBytes(StandardCharsets.UTF_8))), "US-ASCII"));
                this.f53825b.putString((String) pair.first, (String) pair.second);
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not encrypt data: " + e11.getMessage(), e11);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f53827d.set(true);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f53826c;
        a();
        try {
            return this.f53825b.commit();
        } finally {
            b();
            copyOnWriteArrayList.clear();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z5) {
        ByteBuffer allocate = ByteBuffer.allocate(5);
        allocate.putInt(5);
        allocate.put(z5 ? (byte) 1 : (byte) 0);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f6) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(4);
        allocate.putFloat(f6);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i10) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(2);
        allocate.putInt(i10);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j10) {
        ByteBuffer allocate = ByteBuffer.allocate(12);
        allocate.putInt(3);
        allocate.putLong(j10);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        if (str2 == null) {
            str2 = "__NULL__";
        }
        byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        ByteBuffer allocate = ByteBuffer.allocate(length + 8);
        allocate.putInt(0);
        allocate.putInt(length);
        allocate.put(bytes);
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        if (set == null) {
            set = new C5264g(0);
            set.add("__NULL__");
        }
        ArrayList arrayList = new ArrayList(set.size());
        int size = set.size() * 4;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            byte[] bytes = ((String) it.next()).getBytes(StandardCharsets.UTF_8);
            arrayList.add(bytes);
            size += bytes.length;
        }
        ByteBuffer allocate = ByteBuffer.allocate(size + 4);
        allocate.putInt(1);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            byte[] bArr = (byte[]) it2.next();
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        c(str, allocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        SharedPreferencesC4562b sharedPreferencesC4562b = this.f53824a;
        sharedPreferencesC4562b.getClass();
        if (SharedPreferencesC4562b.d(str)) {
            throw new SecurityException(f.h(str, " is a reserved key for the encryption keyset."));
        }
        this.f53825b.remove(sharedPreferencesC4562b.b(str));
        this.f53826c.add(str);
        return this;
    }
}
