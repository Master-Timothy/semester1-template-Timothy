import time

big = list(range(1_000_000))


#lst = ["a", "b", "c"]

#lst[1] #what does it do
#lst.append("d")
#Wlst.insert(0, "e")
#l#st.pop()
#lst.pop(0)



start = time.perf_counter()
_ = big[500000]
end = time.perf_counter() - start
print(f"index access: {end:.6f}s")