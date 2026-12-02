package id;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: renamed from: id.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6497b implements InterfaceC6498c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6498c f25141a;

    /* JADX INFO: renamed from: b */
    public final float f25142b;

    public C6497b(float f10, @NonNull InterfaceC6498c interfaceC6498c) {
        while (interfaceC6498c instanceof C6497b) {
            interfaceC6498c = ((C6497b) interfaceC6498c).f25141a;
            f10 += ((C6497b) interfaceC6498c).f25142b;
        }
        this.f25141a = interfaceC6498c;
        this.f25142b = f10;
    }

    @Override // id.InterfaceC6498c
    /* JADX INFO: renamed from: a */
    public float mo27658a(@NonNull RectF rectF) {
        return Math.max(0.0f, this.f25141a.mo27658a(rectF) + this.f25142b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6497b)) {
            return false;
        }
        C6497b c6497b = (C6497b) obj;
        return this.f25141a.equals(c6497b.f25141a) && this.f25142b == c6497b.f25142b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f25141a, Float.valueOf(this.f25142b)});
    }
}
