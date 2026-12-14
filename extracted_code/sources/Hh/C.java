package Hh;

import android.view.KeyCharacterMap;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public int f6527a;

    public C(int i10) {
        this.f6527a = i10;
    }

    public Character a(int i10) {
        char c2 = (char) i10;
        if ((Integer.MIN_VALUE & i10) != 0) {
            int i11 = i10 & Integer.MAX_VALUE;
            int i12 = this.f6527a;
            if (i12 != 0) {
                this.f6527a = KeyCharacterMap.getDeadChar(i12, i11);
            } else {
                this.f6527a = i11;
            }
        } else {
            int i13 = this.f6527a;
            if (i13 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i13, i10);
                if (deadChar > 0) {
                    c2 = (char) deadChar;
                }
                this.f6527a = 0;
            }
        }
        return Character.valueOf(c2);
    }

    public C() {
        this.f6527a = 0;
    }
}
