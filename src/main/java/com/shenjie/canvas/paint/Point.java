package com.shenjie.canvas.paint;

public class Point {
        double x, y; // Available to our package
        Point(double x, double y){
                this.x=x; this.y=y;
        }

        public String toString() {
                return +this.x+","+this.y;
        }
}
