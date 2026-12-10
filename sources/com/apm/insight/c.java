package com.apm.insight;

import com.apm.insight.l.g;

/* JADX INFO: compiled from: r8-map-id-fd25f6ae73f47ba65cca6d266d3e9b3d3b024ca01ccfa080f0a8dc0e6e77839c */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static com.apm.insight.b.a a = new com.apm.insight.b.a();

    public static void a(Throwable th, String str) {
        if (!e.i().isEnsureEnable() || g.a(th)) {
            return;
        }
        com.apm.insight.f.b.a(th, str, "core_exception_monitor");
    }

    public static com.apm.insight.b.a a() {
        return a;
    }
}
