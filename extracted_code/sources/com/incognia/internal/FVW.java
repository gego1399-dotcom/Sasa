package com.incognia.internal;

import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class FVW {
    public static BufferedReader W() {
        try {
            return new BufferedReader(new FileReader(String.format((String) wGk.jB.getValue(), Arrays.copyOf(new Object[]{Integer.valueOf(Process.myPid())}, 1))));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b() {
        String str;
        try {
            Scanner scanner = new Scanner(new File((String) wGk.MwX.getValue()));
            while (true) {
                try {
                    if (!scanner.hasNextLine()) {
                        str = null;
                        break;
                    }
                    List Q12 = StringsKt.Q1(scanner.nextLine(), new String[]{": "}, 0, 6);
                    if (Q12.size() > 1 && StringsKt.w1((CharSequence) Q12.get(0), (String) wGk.RFH.getValue(), false)) {
                        str = StringsKt.g2((String) Q12.get(1)).toString();
                        break;
                    }
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            scanner.close();
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }
}
