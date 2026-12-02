package id;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: id.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6500e extends C6499d {

    /* JADX INFO: renamed from: a */
    public float f25143a = -1.0f;

    @Override // id.C6499d
    /* JADX INFO: renamed from: a */
    public void mo27659a(@NonNull C6508m c6508m, float f10, float f11, float f12) {
        c6508m.m27822o(0.0f, f12 * f11, 180.0f, 180.0f - f10);
        double d10 = f12;
        double d11 = f11;
        c6508m.m27820m((float) (Math.sin(Math.toRadians(f10)) * d10 * d11), (float) (Math.sin(Math.toRadians(90.0f - f10)) * d10 * d11));
    }
}
