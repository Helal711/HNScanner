package com.apm.insight.b;

/* JADX INFO: compiled from: r8-map-id-fd25f6ae73f47ba65cca6d266d3e9b3d3b024ca01ccfa080f0a8dc0e6e77839c */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static long a;
    public static long b;
    public volatile boolean c = false;

    public void a(String str) {
        this.c = true;
    }

    public void b(String str) {
        this.c = false;
    }

    public boolean a() {
        return false;
    }
}
