package p105ei;

import bi.C1336h;
import p309nh.AbstractRunnableC8716a;

/* JADX INFO: renamed from: ei.z0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4329z0 extends AbstractRunnableC8716a<Integer> {
    public AbstractC4329z0() {
        super("rbx.game.orientation");
    }

    /* JADX INFO: renamed from: j */
    public static boolean m21239j() {
        return true;
    }

    @Override // p309nh.AbstractRunnableC8716a
    /* JADX INFO: renamed from: f */
    public long mo21241f() {
        return C1336h.m7066a().mo7343n();
    }

    @Override // p309nh.AbstractRunnableC8716a
    /* JADX INFO: renamed from: g */
    public int mo21242g() {
        return 3;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo15560h(int i10);

    @Override // p309nh.AbstractRunnableC8716a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo21240a(Integer num) {
        mo15560h(num.intValue());
    }
}
