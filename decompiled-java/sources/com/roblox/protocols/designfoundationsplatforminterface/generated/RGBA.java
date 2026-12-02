package com.roblox.protocols.designfoundationsplatforminterface.generated;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class RGBA {

    /* JADX INFO: renamed from: a */
    final double f12759a;

    /* JADX INFO: renamed from: b */
    final double f12760b;

    /* JADX INFO: renamed from: g */
    final double f12761g;

    /* JADX INFO: renamed from: r */
    final double f12762r;

    public RGBA(double d10, double d11, double d12, double d13) {
        this.f12762r = d10;
        this.f12761g = d11;
        this.f12760b = d12;
        this.f12759a = d13;
    }

    public double getA() {
        return this.f12759a;
    }

    public double getB() {
        return this.f12760b;
    }

    public double getG() {
        return this.f12761g;
    }

    public double getR() {
        return this.f12762r;
    }

    public String toString() {
        return "RGBA{r=" + this.f12762r + ",g=" + this.f12761g + ",b=" + this.f12760b + ",a=" + this.f12759a + "}";
    }
}
