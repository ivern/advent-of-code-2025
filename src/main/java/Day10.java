import aoc.Day;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@SuppressWarnings("unused")
public class Day10 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        long total = 0L;

        for (String line : input) {
            Machine machine = Machine.fromInput(line);

            if (machine.lights() == 0) {
                continue;
            }

            Set<Integer> seen = new HashSet<>();
            Deque<LightTransition> fringe = new ArrayDeque<>();

            for (List<Integer> button : machine.buttons()) {
                fringe.addLast(new LightTransition(0, button, 0));
            }

            while (!fringe.isEmpty()) {
                LightTransition transition = fringe.removeFirst();

                int nextLights = transition.lights();
                for (int i : transition.button()) {
                    nextLights ^= 1 << i;
                }

                if (nextLights == machine.lights()) {
                    total += transition.depth() + 1;
                    break;
                }

                if (seen.contains(nextLights)) {
                    continue;
                }
                seen.add(nextLights);

                for (List<Integer> button : machine.buttons()) {
                    fringe.addLast(new LightTransition(nextLights, button, transition.depth() + 1));
                }
            }
        }

        return total;
    }

    @Override
    protected Long partTwo(List<String> input) {
        long total = 0L;

//        for (String line : input) {
//            Machine machine = Machine.fromInput(line);
//
//            List<Integer> joltage = new ArrayList<>();
//            for (int i = 0; i < machine.joltage().size(); ++i) {
//                joltage.add(0);
//            }
//            Set<List<Integer>> seen = new HashSet<>();
//            Deque<JoltageTransition> fringe = new ArrayDeque<>();
//
//            for (List<Integer> button : machine.buttons()) {
//                fringe.addLast(new JoltageTransition(, button, 0));
//            }
//
//            while (!fringe.isEmpty()) {
//                LightTransition transition = fringe.removeFirst();
//
//                int nextLights = transition.lights();
//                for (int i : transition.button()) {
//                    nextLights ^= 1 << i;
//                }
//
//                if (nextLights == machine.lights()) {
//                    total += transition.depth() + 1;
//                    break;
//                }
//
//                if (seen.contains(nextLights)) {
//                    continue;
//                }
//                seen.add(nextLights);
//
//                for (List<Integer> button : machine.buttons()) {
//                    fringe.addLast(new LightTransition(nextLights, button, transition.depth() + 1));
//                }
//            }
//        }

        return total;
    }

    record LightTransition(int lights, List<Integer> button, int depth) {
    }

    record JoltageTransition(List<Integer> joltage, List<Integer> button, int depth) {
    }

    record Machine(int lights, List<List<Integer>> buttons, List<Integer> joltage) {
        static Machine fromInput(String input) {
            String[] parts = input.split(" ");

            // Reverse the light order so bit positions match what the buttons say
            int lights = 0;
            String lightStr = trim(parts[0]);
            for (int i = lightStr.length() - 1; i >= 0; --i) {
                lights <<= 1;
                if (lightStr.charAt(i) == '#') {
                    lights |= 0x1;
                }
            }

            List<List<Integer>> buttons = new ArrayList<>();
            for (int i = 1; i < parts.length - 1; ++i) {
                buttons.add(toIntegerList(parts[i]));
            }

            List<Integer> joltage = toIntegerList(parts[parts.length - 1]);

            return new Machine(lights, buttons, joltage);
        }

        static List<Integer> toIntegerList(String s) {
            return Arrays.stream(trim(s).split(","))
                    .mapToInt(Integer::parseInt)
                    .boxed()
                    .toList();
        }

        static String trim(String s) {
            return s.substring(1, s.length() - 1);
        }
    }

}
