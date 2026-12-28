package org.aspose.diagram;

class UnitHelper {
	
	static double EMUsPerPt = 12700;
	static int PositiveFixedAnglePerDegree = 60000;

    static double emuToPt(int w) {
        return w / EMUsPerPt;
    }

    static int ptToEmu(double w) {
        return (int) (w * EMUsPerPt + 0.5);
    }

    static double from60000ths(int r) {
        return (double) r / PositiveFixedAnglePerDegree;
    }

    static int to60000ths(double r) {
        return (int) (r * PositiveFixedAnglePerDegree);
    }
}
