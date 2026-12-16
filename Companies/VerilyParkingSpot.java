package Companies;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class VerilyParkingSpot {
    public class Spot {
        public String spotId;
        public boolean isOccupied;
        public String size; // 如果外部传 String，可在构造或 setter 里转成 Size

        public Spot(String spotId, boolean isOccupied, String size) {
            this.spotId = spotId;
            this.isOccupied = isOccupied;
            this.size = size;
        }
    }

    public class ParkingGarage {

        /**
         * 返回可用车位的 spotId；如果没有合适车位返回 "-1"。
         * 规则：未占用 + 车位尺寸 >= 车辆尺寸；优先分配刚好匹配的最小车位。
         */
        public String findSpot(List<Spot> garage, String vehicleSize) {
            if (garage == null || garage.isEmpty()) {
                return "-1";
            }

            int targetRank = sizeRank(vehicleSize);
            if (targetRank == -1) {
                return "-1";
            }

            Spot bestSpot = null;
            int bestRank = Integer.MAX_VALUE;

            for (Spot spot : garage) {
                if (spot == null || spot.isOccupied) {
                    continue;
                }
                int spotRank = sizeRank(spot.size);
                if (spotRank < targetRank) {
                    continue;
                }

                // 刚好匹配（如 M 停 M），直接选中并短路退出
                if (spotRank == targetRank) {
                    bestSpot = spot;
                    break;
                }

                // 车位比车大，挑目前能找到的最小车位（先出现的优先）
                if (spotRank < bestRank) {
                    bestRank = spotRank;
                    bestSpot = spot;
                }
            }

            if (bestSpot == null) {
                return "-1";
            }

            bestSpot.isOccupied = true;
            return bestSpot.spotId;
        }

        /**
         * 这是AI给我写的，还是很有必要的，不然比较String大小特别烦！
         * @param size
         * @return
         */
        private int sizeRank(String size) {
            if (size == null) {
                return -1;
            }
            return switch (size.trim().toUpperCase()) {
                case "S" -> 1;
                case "M" -> 2;
                case "L" -> 3;
                default -> -1;
            };
        }
    }

    public void main (String[] args) {
        ParkingGarage pg = new ParkingGarage();
        List<Spot> garage = new ArrayList<>();
        garage.add(new Spot("101", false, "S"));
        garage.add(new Spot("102", false, "M"));
        garage.add(new Spot("103", false, "L"));
        garage.add(new Spot("104", false, "L"));
        garage.add(new Spot("105", false, "S"));

        System.out.println(pg.findSpot(garage, "M")); // 102
        System.out.println(pg.findSpot(garage, "S")); // 101
        System.out.println(pg.findSpot(garage, "L")); // 103
        System.out.println(pg.findSpot(garage, "M")); // 104（102已占，103已占，挑最小可用大车位104）
        System.out.println(pg.findSpot(garage, "S")); // 105（101已占，挑最小可用S车位105）
        System.out.println(pg.findSpot(garage, "L")); // -1（103、104都已占）

        ParkingGarage pg2 = new ParkingGarage();
        System.out.println(pg2.findSpot(garage, "M")); // 102
        System.out.println(pg2.findSpot(garage, "S")); // 101
        System.out.println(pg2.findSpot(garage, "L")); // 103

    }
}
