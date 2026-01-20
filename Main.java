Time Complexity: O(rows × cols × log(cells))
        - Visit each cell once: O(rows × cols)
- For each island, normalize and sort coordinates
- Sorting small island: O(island_size × log(island_size))
        - Practically: O(rows × cols) as sorting is negligible

Space Complexity: O(rows × cols)
- Visited array: O(rows × cols)
- Set of shapes: O(number of islands)
- Island coordinates list: O(island_size)
- Recursion stack: O(rows × cols) worst case